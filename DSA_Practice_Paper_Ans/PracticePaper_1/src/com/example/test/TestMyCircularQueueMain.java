package com.example.test;

import java.util.Scanner;

import com.example.stacks.MyCircularQueue;

public class TestMyCircularQueueMain {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int size = sc.nextInt();
		
		MyCircularQueue q= new MyCircularQueue(size);
		
		int count = q.acceptArrayEmelemnts(size,sc);

	System.out.println("Number of elements removed : "+count);
		
		
		
		
		
//		q.displayQueue();
//		
//		q.enQueue(10);
//		q.enQueue(23);
//		q.enQueue(5);
//		q.enQueue(17);
//		q.enQueue(42);
//		q.enQueue(8);
//		q.enQueue(31);
//		q.enQueue(42);
//		q.enQueue(8);
//		q.enQueue(31);
//
//		int val = q.deQueue();
//		q.displayQueue();
//		
//		q.enQueue(-1);
//		
//		System.out.println("Data dequed successfully : "+val);
//		q.displayQueue();
		
	}

}
