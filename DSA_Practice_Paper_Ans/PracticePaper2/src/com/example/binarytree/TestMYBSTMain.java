package com.example.binarytree;

import java.util.Scanner;

public class TestMYBSTMain {

	public static void main(String[] args) {
		
		  Scanner sc = new Scanner(System.in);

	        System.out.println("Enter number of nodes:");
	        int n = sc.nextInt();

	        int arr[] = new int[n];
	        System.out.println("Enter elements:");
	        for (int i = 0; i < n; i++)
	            arr[i] = sc.nextInt();

	        MyBST bt = new MyBST();
	        
	        bt.root=bt.bulidTree(arr, 0);
	        
	        int min =  Integer.MIN_VALUE;
	        int max =  Integer.MAX_VALUE;
	        
	        if(bt.isBst(bt.root, min, max)) {
	        	System.out.println("Tree is BST");
	        }
	        else {
	        	System.out.println("Tree is Not BST");
	        }

	}

}
