package QueueInterface;

import java.util.LinkedList;
import java.util.Queue;

public class QueueBasics {
    public static void main(String[] args) {
        Queue<Integer> qu= new LinkedList<>();

        //add elements
        qu.add(10);
        qu.add(5);
        qu.add(30);
        qu.add(20);
        System.out.println("initial queue: "+qu);

        //offer
        qu.offer(25);
        System.out.println("after adding 25 using offer : " +qu);

        //element ->throws exception if qu is empty,else returns head
        System.out.println("head using element "+qu.element());

        //peek ->returns null if qu is empty,else returns head
        System.out.println("head using peek "+qu.peek());

        //remove ->throws exception if qu is empty() else returns and removes head
        System.out.println(qu.remove());
        System.out.println("after remove : "+qu);

        //poll ->returns null if qu is empty() else returns and removes head
        System.out.println(qu.poll());
        System.out.println("after poll : "+qu);


        //here we prefer offer,peek and poll for dsa
    }
}
