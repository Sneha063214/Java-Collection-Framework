package MapInteface;

import java.util.*;

public class HashMap2 {
    public static void main(String[] args) {
        Map<String,String>mapping=new HashMap<>();

        //insertion
        mapping.put("in","India");
//        mapping.put("in","India2");
        mapping.put("us","United States");
        mapping.put("en","England");

        System.out.println("mapping : "+mapping);

        Map<String,String>table=new HashMap<>();
        table.put("br","Brazil");
        System.out.println("before : "+table);

        //adding all entries of mapping into table
        table.putAll(mapping);
        System.out.println("After : "+table);

        //deletion->remove
        table.remove("us");
        System.out.println(table);

        //size
        System.out.println(table.size());

        //clear
//        table.clear();
//        System.out.println(table.size());

        //putIfAbsent(k,v)
        table.putIfAbsent("ir","Ireland");
        table.putIfAbsent("in","India3");
        System.out.println("after put if absent : "+table);

        //get
        System.out.println(table.get("br"));

        //getOrDefault
        System.out.println(table.getOrDefault("us","NONE"));
        System.out.println(table.getOrDefault("br","NONE"));

        //containsKey
        System.out.println(table.containsKey("us"));

        //containsValue
        System.out.println(table.containsValue("Ireland"));

        //replace(k,v)
        System.out.println("table : "+table);
        table.replace("in","Indonesia");
        System.out.println("table now : "+table);

        //remove(k,v)->removes whole entry
        table.remove("in","Indonesia");
        System.out.println(table);

        //keySet
        Set<String>keyset=table.keySet();
        System.out.println("keys are : " +keyset);
        //values
        Collection<String> valueCollection=table.values();
        System.out.println("the values are : "+valueCollection);

        //entrySet
        Set<Map.Entry<String,String>>entryset=table.entrySet();
        System.out.println("the entry set is : "+entryset);

        //iterating over a set
        Map<Integer,String>mp=new HashMap<>();
        mp.put(1,"sneha");
        mp.put(2,"kartik");

        for(Map.Entry<Integer,String> entry:mp.entrySet()){
            System.out.println("key : "+entry.getKey()+" "+"value : "+entry.getValue() );
        }

        //repeat same for linkedHashmap,treeMap also




    }
}
