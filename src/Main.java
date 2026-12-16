import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Main{
    public static void main(String[] args) {
        //collection or list->interface

//        Arraylist->concrete class
        ArrayList <Integer> list=new ArrayList<>();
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

        List<Integer> list2=new ArrayList<>();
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

        List<Integer> list3=new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(14);

        System.out.println(list3.get(2));//fetch element at specific index


        System.out.println("before set : "+list3);
        list3.set(0,100);//specify at which index u want to set the new value and overwite the prev value
        System.out.println("after set : "+list3);

        //toArray method->used to convert any collection into array

        Object [] arr=list3.toArray();
        for(Object ob:arr){
            System.out.println(ob);
        }


        //contains->check if the given i/p is present in the collection
        System.out.println(list3.contains(100));//true since 100 is present in list3







    }
}