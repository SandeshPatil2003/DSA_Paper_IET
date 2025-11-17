package com.example.stacks;

public class MyStackArray {

	private int [] arr;
	private int top;
	
	

	public MyStackArray() {
		super();
		arr = new int[10];
		top=-1;
	}
	
	public MyStackArray(int size ){
		super();
		arr=new int[size];
		this.top = -1;
	}

	public void push(int val) {
	
		if(!isStackFull()) {
			
			arr[++top]=val;
			
		}else {
			System.out.println("Stack is full " +val+ " cannot be added.");
		}
		
		
	}

	private boolean isStackEmpty() {
		return top == -1;
	}
	
	
	private boolean isStackFull() {
		return top == arr.length-1;
	}

	
	public void displayStack() {
		if(isStackEmpty()) {
			System.out.println("Stack is empty.");
			return;
		}
			for(int i = top;i>=0;i--) {
				System.out.println(arr[i]);
			
		}
	}
	
	public int pop() {
		
		if(isStackEmpty()) {
			System.out.println("Stack is empty cannot pop.");
			return 0;
		}
		int val = arr[top];
		top--;
		return val;
	}

	public boolean isStringPalindrome(String str) {
		int len = str.length();

		for(int i=0;i<len;i++) {
			push(str.charAt(i));
		}
		
		for(int i=0;i<len;i++)
		{
			int lastChar = pop();
			if(str.charAt(i) != lastChar) {
				return false;
			}
		}
		return true;
	}

	
	
}
