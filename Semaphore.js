// This is a simple example to demonstrate all things semaphore, db connection pool, transactions and worker threads

import mongoose from "mongoose";
import { Mutex, Semaphore } from "async-mutex";
import { Worker } from "worker_threads";

// ---------- 1. CONNECTION POOL (maxPoolSize=10) ----------
await mongoose.connect("mongodb://localhost:27017/shop", {
  maxPoolSize: 10, // ✅ at most 10 parallel DB connections
});

const Product = mongoose.model("Product", new mongoose.Schema({
  name: String,
  quantity: Number,
}));
const Order = mongoose.model("Order", new mongoose.Schema({
  userId: String,
  productId: mongoose.Schema.Types.ObjectId,
}));

// ---------- 2. SEMAPHORE (limit concurrency globally in server) ----------
const orderSemaphore = new Semaphore(5); 
// ✅ allow max 5 orders being processed at once in this Node.js process

// ---------- 3. FUNCTION TO OFFLOAD HEAVY WORK TO WORKER THREAD ----------
function generateInvoice(orderId) {
  return new Promise((resolve, reject) => {
    const worker = new Worker("./invoice-worker.js", {
      workerData: { orderId }
    });
    worker.on("message", resolve);
    worker.on("error", reject);
    worker.on("exit", (code) => {
      if (code !== 0) reject(new Error(`Worker stopped with code ${code}`));
    });
  });
}

// ---------- 4. BUY PRODUCT FLOW ----------
async function buyProduct(userId, productId) {
  return orderSemaphore.runExclusive(async () => { 
    // ✅ Semaphore: only 5 concurrent orders at a time

    const session = await mongoose.startSession();
    session.startTransaction();
    try {
      // ---------- 2. TRANSACTION ----------
      const product = await Product.findOneAndUpdate(
        { _id: productId, quantity: { $gte: 1 } },
        { $inc: { quantity: -1 } },
        { session, new: true }
      );

      if (!product) {
        throw new Error("Out of stock");
      }

      const order = await Order.create([{ userId, productId }], { session });

      await session.commitTransaction();
      session.endSession();

      // ---------- 3. WORKER THREAD ----------
      const invoice = await generateInvoice(order[0]._id);

      return { success: true, order: order[0], invoice };
    } catch (err) {
      await session.abortTransaction();
      session.endSession();
      throw err;
    }
  });
}


