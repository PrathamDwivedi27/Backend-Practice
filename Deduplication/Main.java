public class Main {
    public static void main(String[] args){
        System.out.println("Deduplication Engine");

        DeduplicationQueue hevoQueue = new DeduplicationQueue();

        Event ev1 = new Event("txn_101", "{amount: 50}");
        Event ev2 = new Event("txn_102", "{amount: 20}");
        Event duplicateEv1 = new Event("txn_101", "{amount: 50}"); // Arrived again!

        System.out.println("--- Incoming Events ---");
        hevoQueue.enqueue(ev1);
        hevoQueue.enqueue(ev2);
        
        // This will be caught by the HashSet and ignored!
        hevoQueue.enqueue(duplicateEv1); 

        System.out.println("\n--- Processing Events ---");
        hevoQueue.processNext(); // Processes txn_101
        hevoQueue.processNext(); // Processes txn_102
        hevoQueue.processNext(); // Nothing left, returns null
    }
}