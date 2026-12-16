package Comparator_and_Comparable;

import java.util.*;

public class Main {
    public static void main(String[] args) {
//        List<Integer>list=new ArrayList<>();
//        list.add(15);
//        list.add(8);
//        list.add(2);
//        list.add(90);
//
//        System.out.println(list);
//
//        //to sort
//        Collections.sort(list);
//        System.out.println("sorted : "+list);

        //custom sorting logic k liye ->custom comparator logic likhna padega


//        List<Student>students=new ArrayList<>();
//        students.add(new Student("sneha",21,45));
//        students.add(new Student("rachu",17,62));
//        students.add(new Student("kartik",17,49));
//        students.add(new Student("ravi",51,70));

        //using comparable

//        System.out.println("students : "+students);
//        Collections.sort(students);
//        System.out.println("sorted: "+students);

        //if i want these students to be printed based on criteria using comparator

//        Collections.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                //sort based on weight
//                return o1.weight-o2.weight;
//            }
//        });

        //if comparator is defined in another class
//        Collections.sort(students,new WeightComparator());


        //using lambda expression

//        Collections.sort(students,(Student o1, Student o2)-> o1.weight-o2.weight);


//        System.out.println("sorted on basis of weights : "+students);



        Integer[]arr={5,1,7,2,8,4};

        //ascending
        Arrays.sort(arr,new RevComparator());

        //custom comparator

        for(int num:arr){
            System.out.print(num+" ");
        }










    }
}
