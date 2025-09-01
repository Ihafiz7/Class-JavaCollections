package com.hafiz.javamethod.CollectionsExmp;

public class GenericExample {

    public static void main(String[] args) {
        Integer[] intarray = {1, 2, 3};
        String[] strArray = {"Hafiz", "Saams", "Momin"};

        GenericMethod.printArray(intarray);
        GenericMethod.printArray(strArray);

        Box<Integer> intbox = new Box<>();
        intbox.set(Integer.MIN_VALUE);
        System.out.println("Value: " + intbox.get());

        Squre<Integer> intSq = new Squre<>();
        int x = 5;
        System.out.println("Square of " + x + " = " + intSq.squareValue(x));

        Squre<Double> dblSq = new Squre<>();
        Double y = 3.14;
        System.out.println("Square of " + y + " = " + dblSq.squareValue(y));
        
        ProccedData data = new ProccedData();
        data.printProcessor("Hello");
        System.out.println("PrintValue: " + data.printValue("Hello is not gonna br printed"));
        
        MyStack<String> stack = new MyStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");
        
        System.out.println("Stack: " + stack);
        System.out.println("Stack: " + stack.peek());//last value added
        System.out.println("Stack: " + stack.pop());////last value remove
        System.out.println("Stack: " + stack.pop());
        System.out.println("Stack: " + stack);

    }
}
