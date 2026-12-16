package QueueInterface;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueue1 {
    public static void main(String[] args) {
        Queue<Integer>pq=new PriorityQueue<>();

        //default behaviour ->integer ->value less->higher priority->minHeap
//        pq.offer(40);
//        pq.offer(30);
//        pq.offer(10);
//        pq.offer(20);
//        System.out.println(pq);
//        System.out.println(pq.poll());
//        System.out.println(pq);
//        System.out.println(pq.poll());
//        System.out.println(pq);

        Queue<Integer>pq2=new PriorityQueue<>((a,b)->b-a);
        //here behaviour ->integer ->value higher->higher priority->maxHeap

        pq2.offer(40);
        pq2.offer(30);
        pq2.offer(10);
        pq2.offer(20);

        System.out.println(pq2);
        System.out.println(pq2.poll());
        System.out.println(pq2);
        System.out.println(pq2.poll());
        System.out.println(pq2);



    }
}
