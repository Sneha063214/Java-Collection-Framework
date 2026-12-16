package ListClasses;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedList1 {
    public static void main(String[] args) {
        LinkedList<Integer> l1=new LinkedList<>();

        //adding the elements
        l1.add(10);
        l1.add(20);
        l1.add(15);
        l1.add(45);
        System.out.println(l1);

        //making a new linked list and adding the elements from that list to l1
        LinkedList<Integer> l2=new LinkedList<>();
        l2.add(35);
        l2.add(25);

        l1.addAll(l2);
        System.out.println(l1);

        //checking the size of ll
        System.out.println(l1.size());

        //removing element from an index
        l1.remove(1);
        System.out.println(l1);

        //removing l2 elements
        l1.removeAll(l2);
        System.out.println(l1);

        //removing all the elements using clear
        l2.clear();
        System.out.println(l2);

        //making an iterator
        Iterator<Integer> it= l1.iterator();

        while(it.hasNext()){
            System.out.println("element : "+it.next());
        }

        //to array
        Object []arr=l1.toArray();
        for(Object obj:arr){
            System.out.print(" "+obj);
        }
        System.out.println();
        //get method
        System.out.println("the element at 3rd index is "+l1.get(2));

        //set method
        l1.set(2,20);
        System.out.println(l1);

        //contains
        System.out.println(l1.contains(15));

        //sort
        //in ascending
        Collections.sort(l1);
        System.out.println("sorted l1 in asc order : "+l1);

        //in descending
        Collections.sort(l1,Collections.reverseOrder());
        System.out.println("sorted l1 in desc order: "+l1);
        l1.add(20);
        l1.add(54);
        l1.add(60);
        l1.add(25);

        System.out.println("after adding a few more elements l1 : "+l1);
        //indexOf
        System.out.println("firstindex of 20: "+l1.indexOf(20));

        l1.add(20);

        //lastIndexOf
        System.out.println("we added 20 ,so l1 now becomes : "+l1);
        System.out.println("the last index of 20 is : "+l1.lastIndexOf(20));

        //isEmpty
        System.out.println("l1 is empty: "+l1.isEmpty());//false
        System.out.println("l2.is empty: "+l2.isEmpty());//true



        //addFirst and addLast

        LinkedList<Integer> l3=new LinkedList<>();
        l3.add(10);
        System.out.println(l3);
        l3.addFirst(1);
        l3.addLast(2);
        System.out.println("after add first and add last l3 : "+l3);

        //remove first and remove last

//        l3.removeFirst();
//        System.out.println(l3);
//
//        l3.removeLast();
//        System.out.println(l3);

        // getfirst and getlast getch the first and last element respectively in a ll

        System.out.println("first element of l3: "+l3.getFirst());
        System.out.println("last element of l3: "+l3.getLast());

        //peek returns the head of the linkedlist
        System.out.println("head of the ll : "+l3.peek());

        l3.addFirst(101);
        System.out.println("befor poll : "+l3);
        //poll->returns and removes the first element from the ll
        System.out.println("first element is : "+l3.poll());
        System.out.println("after poll : "+l3);

        //offer() adds the specified element to the end of the linkedList
        l3.offer(25);
        System.out.println("after offer : "+l3);






    }
}
