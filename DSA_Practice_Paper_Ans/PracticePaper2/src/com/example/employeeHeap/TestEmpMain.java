package com.example.employeeHeap;

import java.util.Arrays;

public class TestEmpMain {

	public static void main(String[] args) {
		
		
		Employee arr [] = {
				 new Employee(1, "Amit", 45000),
	                new Employee(2, "Rohit", 75000),
	                new Employee(3, "Neha", 32000),
	                new Employee(4, "Priya", 91000),
	                new Employee(5, "Sandesh", 60000),
	                new Employee(6, "Karan", 28000),
	                new Employee(7, "Meera", 50000),
	                new Employee(8, "Pooja", 120000),
	                new Employee(9, "Sagar", 38000),
	                new Employee(10, "Nikita", 85000)
		};
		
		Employee[] heapArr = Arrays.copyOf(arr,arr.length);
		Employee[] quickArr = Arrays.copyOf(arr,arr.length);
		
		
		System.out.println("---------ord emp array-----------");
		
		
		//System.out.println(Arrays.toString(arr));
		
	     for(int i = 0; i < arr.length; i++) {
	            System.out.println(arr[i].getSal() ) ;//+ " | " + arr[i].ename + " | " + arr[i].sal);
	        }
		
		System.out.println("---------Heap sort sorted array-----------");
			heapSort(heapArr);
		 for(int i = 0; i < heapArr.length; i++) {
	            System.out.println(heapArr[i].getSal() ) ;//+ " | " + arr[i].ename + " | " + arr[i].sal);
	        }
		//System.out.println(Arrays.toString(heapArr));
	}

	private static void heapSort(Employee[] heapArr) {
		
		int n = heapArr.length;
		
		for(int i = n/2 -1;i>=0;i--) {
			heapify(heapArr,n,i);
		}
		
		for(int i = n-1;i>0;i-- ) {
			Employee temp = heapArr[0];
			heapArr[0]=heapArr[i];
			heapArr[i]=temp;
			
			heapify(heapArr,i,0);
		}
		
	}

	private static void heapify(Employee[] heapArr, int size, int i) {
		
		int largest = i;
		int left = 2*i+1;
		int right= 2*i+2;
		
		if(left < size && heapArr[left].getSal()>heapArr[largest].getSal()) {
			largest=left;
			
		}
		if(right < size && heapArr[right].getSal()>heapArr[largest].getSal()) {
			largest=right;
			
		}
		
		if(largest != i) {
			Employee temp = heapArr[i];
			heapArr[i]=heapArr[largest];
			heapArr[largest]=temp;
			
			heapify(heapArr,size,largest);
		}
		
		
	}
	
//	public void diaplayEmpArray() {
//		
//		   System.out.println("Employee List:");
//	        for(int i = 0; i < count; i++) {
//	            System.out.println(arr[i].empId + " | " + arr[i].ename + " | " + arr[i].sal);
//	        }
//		
//	}

}
