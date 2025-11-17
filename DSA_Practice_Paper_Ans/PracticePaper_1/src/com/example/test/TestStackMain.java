package com.example.test;

import java.util.Scanner;

import com.example.stacks.MyStackArray;

public class TestStackMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		MyStackArray s = new MyStackArray();
		
		
		s.displayStack();
		
//		s.pop();		
//		s.push(10);
//		s.push(23);
//		s.push(44);
//		s.displayStack();
//		
//		int val = 	s.pop();		
//		System.out.println("Poped data is :"+val);
//		s.push(1);
//		s.push(10);
//		s.push(23);
//		s.push(44);
//		s.push(10);
//		s.push(23);
//		s.push(44);
//		s.push(10);
//		s.push(23);
//		s.push(44);
//		
		//s.displayStack();
		
		while(true) {
		System.out.println("Enter a sting : ");
		String str = sc.nextLine();
		
		
//		s.isStringPalindrome(str);
//		s.displayStack();
		

		if(s.isStringPalindrome(str)) {
			System.out.println(str+" is palindrome.");
		}
		else {
			System.out.println(str+" is not palindrome.");
		}
		}

	}

}
