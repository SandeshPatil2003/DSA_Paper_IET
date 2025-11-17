package com.example.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class StringArrayMQ {
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of string array.");
		
		int n = sc.nextInt();
		String [] strArr=new String[n];
		
		System.out.println("Enter "+n+" strings.");
		
		
		for(int i = 0;i<n;i++) {
			System.out.print("Enter string "+(i+1)+" :");
			strArr[i]=sc.next();
		}
		
		String[] arrMerge = Arrays.copyOf(strArr, strArr.length);
        String[] arrQuick = Arrays.copyOf(strArr, strArr.length);
        
        
        System.out.println("------original array-----------");
        System.out.println(Arrays.toString(strArr));
        
        
       
        
        System.out.println("------Array sort using MergSort-------------------");
        
        mergSort(arrMerge,0,arrMerge.length-1);
        
        System.out.println(Arrays.toString(arrMerge));
        
        System.out.println("------Array sort using QuickSort-------------------");
        quickSort(arrQuick,0,arrQuick.length-1);
		
        System.out.println(Arrays.toString(arrQuick));
	}

	private static void quickSort(String[] arrQuick, int low, int high) {
		
		if(low<high) {
			int p= partition(arrQuick,low,high);
			
			quickSort(arrQuick,low,p-1);
			quickSort(arrQuick,p+1,high);
			
		}
			
		
		
	}

	private static int partition(String[] arrQuick, int low, int high) {
		
		int pivot = low;
		int i = low;
		int j = high;
		
		while(i<j) {
			while(i<high  &&  arrQuick[i].compareTo(arrQuick[pivot])<=0) {       //arrQuick[i].cha<=arrQuick[pivot]) {
				i++;
			}
			
			while(j>low && arrQuick[j].compareTo(arrQuick[pivot])>0) {
				j--;
			}
			
			if(i<j) {
				String temp = arrQuick[i];
				arrQuick[i]=arrQuick[j];
				arrQuick[j]=temp;
			}
			
		}
		if(pivot != j) {
			String temp = arrQuick[pivot];
			arrQuick[pivot]=arrQuick[j];
			arrQuick[j]=temp;
		}
		
		
		return j;


	}

	private static void mergSort(String[] arrMerge, int low, int high) {
		
		if(low<high) {
			
			int mid = (low+high) / 2;
			mergSort(arrMerge,low,mid);
			mergSort(arrMerge,mid+1,high);
			
			merg(arrMerge,low,mid,high);
			
			
		}
		
	}

	private static void merg(String[] arrMerge, int low, int mid, int high) {
			
		int n1 = mid - low +1;
		int n2 = high-mid;
		
		String [] leftArr = new String[n1];
		String [] rightArr = new String[n2];
		
		for(int i = 0;i<n1;i++) {
			
			leftArr[i]=arrMerge[low+i];
			
		}
		for(int j = 0;j<n2;j++) {
			
			rightArr[j]=arrMerge[mid+1+j];
			
		}
		int i=0,j=0,k=low;
		
		while(i<n1 && j<n2) {
			if(leftArr[i].compareTo(rightArr[j])<=0) {
				arrMerge[k++]=leftArr[i++];
			}
			else {
				arrMerge[k++]=rightArr[j++];
			}
		}
		
		while(i<n1) {
			arrMerge[k++]=leftArr[i++];
		}
		while(j<n2) {
			arrMerge[k++]=rightArr[j++];
		}
	}

}
