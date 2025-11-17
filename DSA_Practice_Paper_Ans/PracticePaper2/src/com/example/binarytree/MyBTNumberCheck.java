package com.example.binarytree;

import java.util.Scanner;

public class MyBTNumberCheck {

	
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		MyBST bt = new MyBST();
        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        	bt.insertNode(arr[i]);
        }

        bt.inorder();
        
        System.out.println("Enter number to search : ");
        int num  = sc.nextInt();
        
        
        boolean status = bt.inorderSearch(bt.root,num);
        
        if(status) {
        	System.out.println(num+ " found in inorder.");
        }
        else {
        	System.out.println(num+ " Not found in inorder.");
        }
	}
	
	


}
