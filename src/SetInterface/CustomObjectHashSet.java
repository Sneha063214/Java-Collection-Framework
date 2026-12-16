package SetInterface;

import java.util.HashSet;

public class CustomObjectHashSet {
    public static void main(String[] args) {
        HashSet<Student>st=new HashSet<>();
        Student s1=new Student("sneha",1);
        Student s2=new Student("sneha",1);
        Student s3=new Student("sneha",1);

        st.add(s1);
        st.add(s2);
        st.add(s3);
        System.out.println(st);


    }
}
