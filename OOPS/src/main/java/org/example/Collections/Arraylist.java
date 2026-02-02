package org.example.Collections;

import java.util.*;

public class Arraylist {

    public static void main(String[] args) {

        ArrayList<String> l = new ArrayList<>();
        ArrayList<String> l1 = new ArrayList<>();
        // Adding elements
        l.add("Mango");
        l.add("Apple");
        l.add("Banana");
        l.add("Grapes");
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        l1.addAll(l);
        l1.remove(2);
        l1.sort(String::compareTo);
        // Printing arraylist
        a.sort(Integer::compareTo);
        var it = a.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println(l);
        System.out.println(l1);
//        List<String> list = List.of("Apple", "Banana", "Mango");
//
//        list.add("Orange");
//        List<String> il=Collections.unmodifiableList(list);
//        il.add("Guava");
        final List<String> f = new ArrayList<>();
        f.add("One");
        f.add("Two");
        f.remove(0);
        System.out.println(f);

    }
}
