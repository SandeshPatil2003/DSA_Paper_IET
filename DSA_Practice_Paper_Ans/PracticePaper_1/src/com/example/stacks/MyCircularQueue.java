package com.example.stacks;

import java.util.Scanner;

public class MyCircularQueue {
	
	private int [] arr;
	int front;
	int rear;
	int count=0;
	
	public MyCircularQueue() {
		super();
		this.arr = new int[10];
		this.front = -1;
		this.rear = -1;
	}
	
	public MyCircularQueue(int size) {
		super();
		this.arr = new int[size];
		this.front = -1;
		this.rear = -1;
	}
	
	
	private boolean isEmpty() {
		if(front==-1) {
			System.out.println("Queue is empty.");
			return true;
		}
		return false;
		
	}
	
//	private boolean isFull() {
//		if(front==0 && rear == arr.length-1) {
//			System.out.println("Queue is full");
//			return true;
//			
//		}
////		else if(front == (rear+1)% arr.length) {
////			System.out.println("Queue is full");
////			return true;
////		}
//		return false;
//		 	
//	}
	
	private boolean isFull() {
	    if ((rear + 1) % arr.length == front) {
	        System.out.println("Queue is full");
	        return true;
	    }
	    return false;
	}

	
	public boolean enQueue(int val) {
		if(!isFull()) {
			
			if(front==-1)
			front=0;
			
			rear=(rear+1)%arr.length;
			arr[rear] =val;
			System.out.println("added successfully " +val);
			return true;
		}
		return false;
		
	}
	public int deQueue() {
		if(!isEmpty()) {
			
			int val = arr[front];
			if(front == rear) {
				front=-1;
				rear =-1;
			}
			else {
			front=(front+1)% arr.length;
			}
			count++;
			return val;
			
		}
		return -1;
	}
	
	
	public void displayQueue() {
	    if(isEmpty()) {
	        System.out.println("Queue is empty");
	        return;
	    }

	    System.out.println("Queue elements:");

	    int i = front;
	    while(true) {
	        System.out.println(arr[i]);
	        if(i == rear) break;
	        i = (i + 1) % arr.length;
	    }
	}

	public int acceptArrayEmelemnts(int size, Scanner sc) {
		
		System.out.println("Enter "+size+" array elements:");
	
		while (true) {
			System.out.print("Enter array element (Enter -1 to end): ");
			int el = sc.nextInt();
			if(el == -1)
				return count;
			
			if (isFull()) 
				deQueue();
			
				enQueue(el);
		
			
		}
		
	}	
}
