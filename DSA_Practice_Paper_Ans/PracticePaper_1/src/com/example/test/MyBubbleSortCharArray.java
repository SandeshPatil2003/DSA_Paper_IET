package com.example.test;

import java.util.Scanner;

public class MyBubbleSortCharArray {
	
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
		 bubbleSortcharArr(charArr);
		
		System.out.println("Sorted array");
		System.out.println(charArr);
		
		System.out.println("------------------------------------------------");
		
//		System.out.println("Right swap count : "+noOfIteration);
	}

	private static void bubbleSortcharArr(char[] charArr) {
		int iteration=0;
		
		
		for(int i=0;i<charArr.length;i++) {
			int swapCountPerIte=0;
			for(int j=1;j<charArr.length-i;j++) {
				if(charArr[j-1]>charArr[j]) {
					char temp = charArr[j-1];
					charArr[j-1]=charArr[j];
					charArr[j]=temp;
					
					swapCountPerIte++;
				}
			}
			System.out.println("------------------------------------------------");
			System.out.println("Swap count of iteratio "+(i+1)+" is :"+swapCountPerIte);
			System.out.println("------------------------------------------------");
			
			 if(swapCountPerIte == 0) break;
		}
		//return 0;
	}


}
