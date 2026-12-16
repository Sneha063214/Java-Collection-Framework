package SetInterface;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class LinkedHashSet1 {
    public static void main(String[] args) {
        Set<Integer> st=new HashSet<>();
        st.add(40);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(20);
        st.add(20);
        st.add(30);
        System.out.println("hashset : "+st);

        Set<Integer> st2=new LinkedHashSet<>();
        st2.add(40);
        st2.add(10);
        st2.add(10);
        st2.add(10);
        st2.add(10);
        st2.add(10);
        st2.add(20);
        st2.add(20);
        st2.add(30);
        System.out.println("LinkedHashset : "+st2);

        Set<Integer> st3=new TreeSet<>();
        st3.add(40);
        st3.add(10);
        st3.add(10);
        st3.add(10);
        st3.add(10);
        st3.add(10);
        st3.add(20);
        st3.add(20);
        st3.add(30);
        System.out.println("TreeSet : "+st3);




    }
}
