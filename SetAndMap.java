package com.hafiz.javamethod.CollectionsExmp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class SetAndMap {

    public static void main(String[] args) {
        
        //HashMap
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Hafiz");
        map.put(2, "Momin");
        map.put(3, "Noor");
        map.put(1, "Fahad");

        System.out.println(map.keySet());
        System.out.println(map.values());

        for (Map.Entry<Integer, String> m : map.entrySet()) {
            Integer key = m.getKey();
            String value = m.getValue();
            System.out.println("Key: " + key + " Values: " + value);
        }

        System.out.println("Single Value: " + map.get(2));
        System.out.println("Contains? Value: " + map.containsKey(2));
        
        map.putIfAbsent(5, "Hafiz");//if the key dose not exist
        
        
        //Linked HashMap
        Map<Integer, String> map2 = new LinkedHashMap<>();
        map2.put(1, "Hafiz");
        map2.put(2, "Momin");
        map2.put(3, "Noor");
        map2.put(1, "Fahad");
        
        
        //TreeMAp
        Map<Integer, String> map3 = new TreeMap<>();
        map3.put(1, "Hafiz");
        map3.put(2, "Momin");
        map3.put(3, "Noor");
        map3.put(1, "Fahad");
        
        Set<String> names = new HashSet<>();
        names.add("Hafiz");
        names.add("Momin");
        names.add("Noor");
        names.add("Fahad");
        names.add("Kayium");
        
//        for (String name : names) {
//            System.out.println("Name: " + name);
//        }
//        
        Set<String> names1 = new HashSet<>();
        names1.add("Hafiz");
        names1.add("Monisha");
        names1.add("Robiul");
        
        names.addAll(names1);
        
        System.out.println("Names: " + names);

        
        
       
        
        
    }
}
