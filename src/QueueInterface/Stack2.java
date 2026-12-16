package QueueInterface;

import java.util.ArrayDeque;
import java.util.Deque;

public class Stack2 {
    public static void main(String[] args) {
        Deque<Integer>st=new ArrayDeque<>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st);
        System.out.println(st.pop());
        System.out.println(st);

        System.out.println(st.peek());

    }
}
