package com.hafiz.javamethod.CollectionsExmp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListExmple {
    
    

    public static void main(String[] args) {

        ArrayList<String> language = new ArrayList<>();

        //Add values
        language.add("C++");
        language.add("Python");
        language.add("Java");
        language.add("C#");
        language.add("Ruby");

        System.out.println("Language: " + language);

        //add data in specific index
        language.add(1, "JavaScript");
        System.out.println("Language: " + language);

        //Access Element
        System.out.println("At Index 2: " + language.get(2));

        //modifi existing value
        language.set(2, "Go");
        System.out.println("Language: " + language);

        //delete value
        language.remove(0);
        language.remove("C++");
        System.out.println("Language: " + language);

        //check length
        System.out.println("Length: " + language.size());

        //check a value 
        System.out.println("Value: " + language.contains("Rust"));

        System.out.println("For Loop: ");
        for (int i = 0; i < language.size(); i++) {
            System.out.print(language.get(i) + " ");
        }

        System.out.println();

        System.out.println("For Each Loop: ");
        for (String i : language) {
            System.out.print(i + " ");
        }

        System.out.println();

        //lamda style for each
        System.out.println("Lamda style for each : ");
        language.forEach(i -> System.out.print(i + " "));
        System.out.println();

        //Array  to arrayList
        Integer[] arr = {3, 2, 4, 0, 5, 6, 7, 84, 2, 12, 12, 21, 43};
        ArrayList<Integer> num = new ArrayList<>(Arrays.asList(arr));

        //sorting arraylist accending
        Collections.sort(num);
        System.out.println("Sorted: " + num);

        //reverse
        Collections.reverse(num);
        System.out.println("Reverse: " + num);

        //sort decending order
        Collections.sort(num, Collections.reverseOrder());
        System.out.println("Reverse Sort: " + num);

        //clonning
        ArrayList<String> clone = (ArrayList<String>) language.clone();
        System.out.println("Clonned: " + clone);

        clone.clear();
        System.out.println("Clonned: " + clone);

        //convert to array
        String[] langArray = language.toArray(new String[0]);
        System.out.println("String Array:: " + Arrays.toString(langArray));

        //2D Arraylist
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        matrix.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
        matrix.add(new ArrayList<>(Arrays.asList(4, 6, 5)));
        matrix.add(new ArrayList<>(Arrays.asList(8, 7, 9)));

        System.out.println("Matrix: " + matrix);
        
        ArrayList<student> studs = new ArrayList<>();
        studs.add(new student("Hafiz",43));
        studs.add(new student("Momin",44));
        studs.add(new student("Noor",45));
        
        System.out.println("Object: " + studs.get(0));
        System.out.println("Object: " + studs);
        
        for (student stud : studs) {
            System.out.println("Student: " + stud.getName());   
        }
        
        //is empty
        System.out.println(clone.isEmpty());
        
        //sublist 
//        List<String> sub= language.subList(1, 3);
//        ArrayList<String> sub2= (ArrayList<String>)language.subList(1, 3);
//        System.out.println("Sub List: " + sub2);
        
        //equals or not 
//        System.out.println(language.equals(sub));
        
        List<Student12> students = new ArrayList<>(); 
        students.add(new Student12("hafiz", 50));
        students.add(new Student12("momin", 20));
        students.add(new Student12("n oor", 548));
        
        Collections.sort(students,(Student12 s1,Student12 s2) -> s1.name.compareTo(s2.name)); 
        System.out.println("Students: " + students);
        
        Collections.sort(students,(Student12 s1,Student12 s2) -> Integer.compare(s1.age, s2.age));
        System.out.println("Students: " + students);
    }
}

class student{
    private String name ;
    private int age ;

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return  "name = " + name + ", age = " + age ;
    }
    
    

    
    
}
