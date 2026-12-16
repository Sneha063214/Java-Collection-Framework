package MapInteface;

import java.util.HashMap;
import java.util.Map;

public class HashMap1 {
    public static void main(String[] args) {
        Map<Integer,String>mp=new HashMap<>();

        //adding the key value pair in the map
        mp.put(1,"sneha");
        mp.put(2,"kartik");
        mp.put(3,"rachna");
        mp.put(4,"ravi");
        mp.put(5,"raghav");
        System.out.println("initiallly the map is : "+mp);

        //remove the entry
        mp.remove(5);
        System.out.println("map after the removal : " +mp);

        //updating an existing entry
        mp.put(4,"ravindra");
        System.out.println("now mp is :"+mp);

        System.out.println("entry set of the map : ");
        System.out.println(mp.entrySet());

        //traversing the elements in the map

        for(Map.Entry<Integer,String> e:mp.entrySet()){
            //printing the keys in the entry of the map
            System.out.println("key : "+e.getKey());

            //printing the value in the entry of the map
            System.out.println("value : "+e.getValue());

        }

        //to check if the key is present int the map or not
        System.out.println("is the key 2 present in map ? "+mp.containsKey(2));

        //to check if the value is present int the map or not
        System.out.println("is rachna present in the map ? "+mp.containsValue("rachna"));

        //to get a set view of all keys in map
        System.out.println("keys set : "+mp.keySet());

        //to get a collection of all values in map
        System.out.println("values  : "+mp.values());

        //checking if the map is empty?
        System.out.println("is the map empty ? "+mp.isEmpty());

        Map<Integer,String>mp2=new HashMap<>();

        mp2.put(1,"sneha");
        mp2.put(2,"kartik");
        mp2.put(3,"rachna");
        mp2.put(4,"ravi");
        mp2.put(5,"raghav");
        mp2.clear();
        System.out.println("is mp2 empty ? "+mp2.isEmpty());

        //to put all elements of a map into another map
        mp2.put(4,"rahul");
        mp2.put(5,"nai");
        mp2.put(6,null);
        mp.putAll(mp2);
        System.out.println(mp);

        //getOrDefault
        //gives the value associated with the given key if key exists else it returns default value provided
        String a=mp.getOrDefault(1,"kuch ni");
        String b=mp.getOrDefault(6,"kooi ni");
        System.out.println("value for key 1 is "+a);
        System.out.println("value for key 6 is "+b);//here even though the value is null still null (not defaultis returned)
        // because the key toh exists naa

        // To Associate a value with a key if it is absent or currently mapped to null.

        mp.putIfAbsent(7,"anupama");
        mp.putIfAbsent(1,"kittu");
        System.out.println("map after map : "+mp);


//        either add new key-value pairs or update the existing one in the map by merging values using a specified function.

        mp.merge(1,"sharma",(oldValue,newValue)->oldValue+" "+newValue);
        mp.merge(8,"kart",(oldValue,newValue)->oldValue+" "+newValue);
        System.out.println(mp);






    }
}
