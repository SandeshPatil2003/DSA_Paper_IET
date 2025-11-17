package com.example.test;

import java.util.Scanner;

public class MyCharacterInsertionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size :");
		int s = sc.nextInt();
		
		char charArr []= new  char[s];
		
		System.out.println("Enter "+s+" chsrscters in array :");
		
		for(int i =0;i<charArr.length;i++) {
			charArr[i]=sc.next().charAt(0);
			
		}
		System.out.println("org array");
		System.out.println(charArr);
		
		System.out.println("------------------------------------------------");
		int swapCount = sortcharArr(charArr);
		
		System.out.println("Sorted array");
		System.out.println(charArr);
		
		System.out.println("------------------------------------------------");
		
		System.out.println("Right swap count : "+swapCount);
	}

	private static int sortcharArr(char[] charArr) {
		int swapCount=0;
		for(int i =1;i<charArr.length;i++) {
			int j = i-1;
			char key = charArr[i];
			
			while(j>=0 && charArr[j]>key) {
				charArr[j+1]=charArr[j];
				swapCount++;
				j--;
				
				
			}
			charArr[j+1]=key;
			
		}
		return swapCount;
		
		
	}

}
