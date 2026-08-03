import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.PriorityQueue;

public class StackQueue {
    public static void main(String[] args){

        // stack and its methods
        Stack<Integer>st= new Stack<>();

        st.push(10);
        st.push(20);

        st.peek();
        st.pop();
        st.isEmpty();

        st.size();


        // queue and its methods
        Queue<Integer>q= new LinkedList<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);

        q.peek();
        q.poll();
        q.isEmpty();

        // priority Queue

        PriorityQueue<Integer>pq=new PriorityQueue<>();     // min heap
        pq.offer(10);
        pq.offer(20);
        pq.offer(30);

        pq.peek();
        pq.poll();


        // Max heap
        PriorityQueue<Integer> maxPq= new PriorityQueue<>(Collections.reverseOrder());
        maxPq.offer(20);


    }
}
