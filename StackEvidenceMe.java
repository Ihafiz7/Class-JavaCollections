package com.hafiz.javamethod.CollectionsExmp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;

public class StackEvidenceMe {

    public static void main(String[] args) {

//        System.out.println("Result: " + IsValid("({[]}))"));
//        System.out.println("String: " + IsReverse("anna"));
//        System.out.println("Anagram: " + isAnagram());
//        frequencyCount("banana");
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 5, 3, 32, 1, 1, 23, 4, 5, 5, 6, 6, 5};
//        System.out.println("New Arr: " + noDup(arr));
//        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 5, 3, 32, 1, 1, 23, 4, 5, 5, 6, 6, 5);
//        List<String> str = Arrays.asList("hafiz","momin","Momin");
//        System.out.println("Unique: " + unique(num));
//        System.out.println("Unique: " + unique(str));
//        swapWithOutTemp();
        System.out.println(reverse(1234));
    }

    static boolean IsValid(String str) {
        Stack<Character> chars = new Stack<>();
        for (char i : str.toCharArray()) {
            if (i == '(' || i == '{' || i == '[') {
                chars.push(i);
            } else {
                if (chars.isEmpty()) {
                    return false;
                }
                char top = chars.pop();
                if (!(i == ')' && top == '(' || i == '}' && top == '{' || i == ']' && top == '[')) {
                    return false;
                }
            }
        }
        return chars.isEmpty();
    }

    static boolean IsReverse(String str) {
        Stack<Character> stack = new Stack<>();
        StringBuilder reversed = new StringBuilder(str.length());

        for (char s : str.toCharArray()) {
            stack.push(s);
        }
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        System.out.println("SB: " + reversed);
        return str.equals(reversed.toString());
    }

    static boolean isAnagram() {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter two words: ");
        String str1 = input.nextLine();
        String str2 = input.nextLine();

        if (str1.length() != str2.length()) {
            return false;
        }

        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }

    static void frequencyCount(String str) {
        Map<Character, Integer> map = new HashMap<>();
        for (char s : str.toCharArray()) {
//          map.put(s, map.getOrDefault(s, 0) + 1);
            if (map.containsKey(s)) {
                int val = map.get(s);
                map.put(s, val + 1);
            } else {
                map.put(s, 1);
            }

        }
        map.forEach((k, v) -> System.out.println("Char: " + k + " = " + v + " times"));
        System.out.println(map);
    }

    static Set noDup(int[] arr) {

        Set<Integer> set = new HashSet<>();
        for (int i : arr) {
            set.add(i);
        }
        return set;
    }

    public static <T> List<T> unique(List<T> input) {
        Set<T> set = new HashSet<T>(input);
//        for (T t : input) {
//            set.add(t);
//        }
//        List<T> list = new ArrayList<T>();
//        for (T t : set) {
//            list.add(t);
//        }       
//        return list;
        return new ArrayList<>(set);
    }

    static void swapWithOutTemp() {
        int a = 10, b = 20;

        a = a + b; 
        b = a - b;
        a = a - b;

        System.out.println("a = " + a + ", " + "b = " + b);
    }
    
    static int reverse(Integer a){
       int reversed = 0;
       while(a != 0){
           int digit = a % 10;
           reversed = reversed * 10 + digit;
           a /= 10;
       }
    return reversed;
    }
}
