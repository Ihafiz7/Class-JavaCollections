
package com.hafiz.javamethod.CollectionsExmp;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;


public class GenericMethod {
    public static <T> void printArray(T[] arr){
        for (T t : arr) {
            System.out.print( t + " ");
        }
        System.out.println("");
    }  
}
class Squre<T extends Number>{
    public double squareValue(T number){
        return  number.doubleValue()* number.doubleValue();
    }
}
interface Processor<T>{
    void printProcessor(T input);
    T printValue(T input);
}

class ProccedData implements Processor<String>{

    @Override
    public void printProcessor(String input) {
        System.out.println("Printed Processor: " + input);
    }

    @Override
    public String printValue(String input) {
        return "hello";
    }


}

class MyStack<T>{
    private List<T> elements = new ArrayList<>();
    
    public void push(T item){
        elements.add(item);
    }
    
    public T pop(){
        if(elements.isEmpty()){
            throw new EmptyStackException();
        }
        return elements.remove(elements.size() -1);
    }
    
    public T peek(){
        if(elements.isEmpty()){
            throw new EmptyStackException();
        }
//        System.out.println("Type: " + elements.get(elements.size() -1).getClass().getName());
        return elements.get(elements.size() -1);
    }

    @Override
    public String toString() {
        return "MyStack elements= " + elements ;
    }
    
}
class Student12 {
    String name;
    int age;

    public Student12(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student name= " + name + ", age= " + age ;
    }
    
    
}
