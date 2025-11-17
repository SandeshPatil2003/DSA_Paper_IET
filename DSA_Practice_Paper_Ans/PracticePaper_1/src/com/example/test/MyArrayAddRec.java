package com.example.test;
//
//import java.util.Arrays;
//import java.util.Scanner;
//
//public class MyArrayAddRec {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter size of array :");
//		int n = sc.nextInt();
//		int arr[] = new int[n];
//		
//		arr[0]=1;
//		arr[1]=2;
//		arr[2]=3;
//		arr[3]=4;
//		arr[4]=6;
//		System.out.println("Original array");
//		System.out.println(Arrays.toString(arr));
//		int totalSum=0;
//		for(int i = 0;i<arr.length;i++) {
//			 totalSum += arr[i];
//		}
//		for(int i = 0 ;i<arr.length;i++) {
//			int result = addArrayElements(arr,i,totalSum);
//			arr[i]=result;
//			
//		}
//		
//		System.out.println("Added array");
//		System.out.println(Arrays.toString(arr));
//
//	}
//
//	private static int addArrayElements(int[] arr, int i,int totalSum) {
//		int sum=0;
//		
//		for(int j = 0 ;j<arr.length;j++) {
//			if(i == j)
//				continue;
//			
//		       int val = (j < i) ? arr[j] % totalSum : arr[j];
//		        sum += val;
//			
////			if(j<i) {
////				int val = arr[j]%totalSum;
////				sum+=val;
////				continue;
////				
////			}
////			sum+=arr[j];
//		}
//		
//		return sum;
//	}
//
//}
import java.util.Arrays;
import java.util.Scanner;

public class MyArrayAddRec {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(arr));

        // Compute total sum of array
        int totalSum = 0;
        for(int num : arr) totalSum += num;

        // Replace each element using recursion
        replaceElements(arr, 0, totalSum);

        System.out.println("Updated array: " + Arrays.toString(arr));
        sc.close();
    }

    // Recursive function to replace each element
    private static void replaceElements(int[] arr, int index, int totalSum) {
        if(index == arr.length) return;

        int original = arr[index];
        int sum = 0;

        for(int j=0; j<arr.length; j++) {
            if(j == index) continue;
            // Use original value if already updated
            int val = (j < index) ? arr[j] % totalSum : arr[j];
            sum += val;
        }

        arr[index] = sum;

        // Recur for next element
        replaceElements(arr, index + 1, totalSum);
    }
}
