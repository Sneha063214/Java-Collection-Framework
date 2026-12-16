package QueueInterface;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ArrayDeque1 {
    public static void main(String[] args) {
        Deque<Integer>q=new ArrayDeque<>();
        q.offer(10);
        System.out.println(q);
        q.offerFirst(5);
        q.offerLast(15);
        System.out.println(q);

        q.pollFirst();
        q.pollLast();
        System.out.println(q);

        System.out.println(q.size());
        q.clear();
        System.out.println(q);


        q.offer(10);
        System.out.println(q);
        q.offerFirst(5);
        q.offerLast(15);

        System.out.println(q.peek());
        System.out.println(q.peekFirst());
        System.out.println(q.peekLast());

    }
}
