package com.hafiz.javamethod.CollectionsExmp;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        //works on lifo(Last in Fast out)
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");
        
        System.out.println("Stack: " + stack);
        System.out.println("Stack: " + stack.peek());//last value added
        System.out.println("Stack: " + stack.pop());////last value remove
        System.out.println("Stack: " + stack.pop());
        System.out.println("Stack: " + stack);
        
        System.out.println("-----------");
        System.out.println("-----------");
        
        //queue - works first in first out
        
        Queue<String> queue = new LinkedList<>();
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");
        queue.offer("D");
        
        System.out.println("Queue: " + queue);
        System.out.println("Queue: " + queue.peek());//first value added
        System.out.println("Queue: " + queue.poll());//first value to remove
        System.out.println("Queue: " + queue.poll());
        System.out.println("Queue: " + queue);
        
        System.out.println("-----------");
        System.out.println("-----------");
        
        //priorityQueue
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();//defult alphaNumeric/alphabatical sorted, fifo
        pq.add(40);
        pq.add(4);
        pq.add(30);
        pq.add(60);
        pq.add(1);
        
        System.out.println("Queue: " + pq);
        System.out.println("Queue: " + pq.peek());//first value added
        System.out.println("Queue: " + pq.poll());//first value to remove
        System.out.println("Queue: " + pq.poll());
        System.out.println("Queue: " + pq);
        
        
        
    }
}
