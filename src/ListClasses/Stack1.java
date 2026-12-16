package ListClasses;

import java.util.*;

public class Stack1 {
    public static void main(String[] args) {
        List<Integer> list=new Stack<>();
//        List<Integer> list=new ArrayList<>();
//        Collection <Integer> collection=new ArrayList<>();

        list.add(10); //adds element to end of list
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        list.remove(2);//removes element at index 2
        System.out.println(list);

        List<Integer> list2=new Stack<>();
        list2.add(101);
        list2.add(102);
        list2.add(20);

        list.addAll(list2);//pushes all elements of list2 into list
        System.out.println(list);

        list.removeAll(list2);
        System.out.println(list);

        System.out.println(list.size());//no of elements in list

        System.out.println("list2 : "+list2);

        list2.clear();//removes all elements of a list
        System.out.println(list2.size());


        //iterator
        Iterator<Integer> iterator=list.iterator();
        while(iterator.hasNext()){
            System.out.println("element : "+iterator.next());
        }

        List<Integer> list3=new Stack<>();
        list3.add(11);
        list3.add(12);
        list3.add(14);

        System.out.println(list3.get(2));//fetch element at specific index


        System.out.println("before set : "+list3);
        list3.set(0,100);//specify at which index u want to set the new value and overwite the prev value
        System.out.println("after set : "+list3);

        //toArray method->used to convert any collection into array

        Object [] arr1=list3.toArray();
        for(Object ob:arr1){
            System.out.println(ob);
        }


        //contains->check if the given i/p is present in the collection
        System.out.println(list3.contains(100));//true since 100 is present in list3



        Stack<Integer> arr=new Stack<>();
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
       Stack<Integer> arr2=(Stack<Integer>)arr.clone();
        System.out.println(arr2);

        //ensureCapacity specifies the total number of elements an arraylist must contain;

        Stack<Integer> newlist=new Stack<>();
        newlist.ensureCapacity(100);


        //to check if arraylist is empty use isEmpty()->returns true if empty
        System.out.println(newlist.isEmpty());//true

        System.out.println(arr.isEmpty());

        //search any specified element inthe arraylist and returns its index ->indexOf

        System.out.println(arr2.indexOf(40));// o/p-> for this is 1


        //creating a stack
        Stack<Integer> st=new Stack<>();

        //push the elements on top of stack ->push()
        st.push(10);
        System.out.println("stack is : "+st);
        st.push(20);
        System.out.println("stack is : "+st);
        st.push(30);
        System.out.println("stack is : "+st);
        st.push(40);

        System.out.println("stack is : "+st);

        //pop operation in stack -> returns removes the element from top of stack

        System.out.println("popped element is : "+st.pop());
        System.out.println("after pop the stack becomes : "+st);

        //peek ()->used to see /fetch the top element from the stack.It does not remove any element
        System.out.println("top element in the stack is : "+st.peek());
        System.out.println("after peek operation the stack is : "+st);


        // to search any element in the stack ->use search ->it returns index(1 -based) of element if found
        // -1 if element is not found
        System.out.println(st.search(11));
        System.out.println(st.search(30));
        System.out.println(st.search(20));
        System.out.println(st.search(10));

        //to check if stack is empty
        System.out.println("stack is empty? : "+st.empty());



    }
}
