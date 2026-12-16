package SetInterface;

import java.util.HashSet;
import java.util.Set;

public class HahSetBasics {
    public static void main(String[] args) {
        Set<Integer>st=new HashSet<>();

        //adding elements
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        //only 1 10 will be added
        st.add(20);
        st.add(20);
        st.add(20);

        st.add(30);
        st.add(30);

        st.add(40);

        System.out.println("set is  : "+st);

        //retain all explanation
        Set<Integer> set1=new HashSet<>();
        Set<Integer> set2=new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);

        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);
        System.out.println("set 1 is : "+set1);
        set1.retainAll(set2);//set 1 me set1 aur set2 ka intersection store ho jaega;
        System.out.println("after retain all set1 is :"+set1);


        //to check if all elements of set2 are present in set1
        System.out.println("all elem of set2 are in set1 : "+ set1.containsAll(set2));
        //set1->has ->[3,4]
        System.out.println("all elem of set1 are in set2 :"+set2.containsAll(set1) );

    }
}
