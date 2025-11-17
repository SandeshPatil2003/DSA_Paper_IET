package com.example.binarytree;

public class MyBST {
	
	Node root;
	
	class Node{
		int data;
		Node left;
		Node right;
		
		public Node(int data) {
			this.data=data;
			left=right=null;
			
		}
		
	}

	public MyBST() {
		super();
		this.root = null;
	}
	
	
	public Node bulidTree(int arr[],int i) {
		
		if(i>=arr.length) return null;
		
		Node node = new Node(arr[i]);
		
		node.left = bulidTree(arr,2*i+1);
		
		node.right = bulidTree(arr,2*i+2);
		
		
		return node;
		
		
	}
	
	public boolean isBst(Node root, int min, int max) {
		
		if(root == null) return true;
		
		if(root.data<=min || root.data >= max) return false;
		
		return isBst(root.left,min,root.data) && isBst(root.right,root.data,max);
		
	}
		
	public void insertNode(int val) {
		root = insertData(root,val);
	}


	private Node insertData(Node root, int val) {
		Node newNode = new Node(val);
		if(root == null) {
			root=newNode;
			return root;
		}
		else {
		if( val < root.data ) {
			root.left = insertData(root.left,val);
		}
		else {
			root.right = insertData(root.right,val);
		}
	 }
		return root;
	}
	
	public void inorder() {
		System.out.println("----------------Inorder Traversal---------------");
		inorderTraversal(root);
		System.out.println();
	}


	private void inorderTraversal(Node root) {
		if(root != null) {
			inorderTraversal(root.left);
			System.out.print(root.data+", ");
			inorderTraversal(root.right);
		}
		
	}
	
	public boolean inorderSearch(Node root, int searchData ) {
		
		if(root == null)
		return false;
		
		if(inorderSearch(root.left, searchData))
			return true;
		
		if(root.data == searchData) {
			return true;
		}
		
		if(inorderSearch(root.right, searchData))
			return true;
		
		return false;
		
		
	}
}
