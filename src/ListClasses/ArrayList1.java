package ListClasses;

import java.util.ArrayList;

import java.util.Collections;

public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>();
        arr.add(30);
        arr.add(20);
        arr.add(55);
        arr.add(40);
        arr.add(6);
        System.out.println("printing entire list : "+arr);
        Collections.sort(arr);//in ascending order

        System.out.println(arr);

        //sorting in descending order:
        Collections.sort(arr, Collections.reverseOrder());
        System.out.println(arr);

        //creating clone or shallow copy of an array list
        ArrayList<Integer> arr2=(ArrayList<Integer>)arr.clone();
        System.out.println(arr2);

        //ensureCapacity specifies the total number of elements an arraylist must contain;

        ArrayList<Integer> newlist=new ArrayList<>();
        newlist.ensureCapacity(100);


        //to check if arraylist is empty use isEmpty()->returns true if empty
        System.out.println(newlist.isEmpty());//true

        System.out.println(arr.isEmpty());

        //search any specified element inthe arraylist and returns its index ->indexOf

        System.out.println(arr2.indexOf(40));// o/p-> for this is 1



    }

}
