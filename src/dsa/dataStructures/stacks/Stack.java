package com.arvind.dataStructures.stacks;

public class Stack {
    int[] arr;
    int top;
    int capacity;

    Stack(int size){
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    void push(int x){
        if(top == capacity -1) return;
        arr[++top] = x;
    }

    int pop(){
        if(top == -1)return -1;
        return arr[top--];
    }

    int peek(){
        if(top == -1) return -1;
        return arr[top];
    }

    boolean isEmpty(){
        return top == -1;
    }

    
}
