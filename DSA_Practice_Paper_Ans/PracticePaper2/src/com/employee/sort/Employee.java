package com.employee.sort;

import java.util.Arrays;
import java.util.Scanner;

public class Employee {
	private int empId;
	private String ename;
	private double sal;
	private int count = 15;
	
	
	private Employee [] arr = new Employee[20];
	
	

  
    
	
	public Employee() {
		super();
		
		  arr[0] = new Employee(1, "Amit", 45000);
		    arr[1] = new Employee(2, "Rohit", 75000);
		    arr[2] = new Employee(3, "Neha", 32000);
		    arr[3] = new Employee(4, "Priya", 91000);
		    arr[4] = new Employee(5, "Sandesh", 60000);
		    arr[5] = new Employee(6, "Karan", 28000);
		    arr[6] = new Employee(7, "Meera", 50000);
		    arr[7] = new Employee(8, "Pooja", 120000);
		    arr[8] = new Employee(9, "Sagar", 38000);
		    arr[9] = new Employee(10, "Nikita", 85000);
		    arr[10] = new Employee(11, "Ramesh", 25000);
		    arr[11] = new Employee(12, "Sonal", 70000);
		    arr[12] = new Employee(13, "Jay", 150000);
		    arr[13] = new Employee(14, "Vikas", 42000);
		    arr[14] = new Employee(15, "Tina", 95000);
		
	}
	
	public Employee(int empId, String ename, double sal) {
		super();
		this.empId = empId;
		this.ename = ename;
		this.sal = sal;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}
	
	
	
	public void bubbleSortEmpArray() {
		
		for(int i=0;i<count-1;i++) {
			boolean flag = false;
			
			for(int j=1;j<count-i;j++) {
				
				if(arr[j-1].getSal()>arr[j].getSal()) {
					Employee temp = arr[j-1];
					arr[j-1] = arr[j];
					arr[j]=temp;
					
					flag=true;
					
				}
			}
			if(flag == false)
				break;
		}
		
	}
	
//	public void insertionSort() {
//		
//	}
	
	public void diaplayEmpArray() {
	
		   System.out.println("Employee List:");
	        for(int i = 0; i < count; i++) {
	            System.out.println(arr[i].empId + " | " + arr[i].ename + " | " + arr[i].sal);
	        }
		
	}
	
	public void addEmployee() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter employee id :");
		int eid = sc.nextInt();
		
		System.out.print("\nEnter employee name :");
		String ename= sc.next();
		System.out.print("\nEnter employee salary :");
		double sal = sc.nextDouble();
		
		Employee e = new Employee(eid,ename,sal);
		
		insertionSort(e);
		count++;
		
		
		
	}

	

	private void insertionSort(Employee e) {
		
//		for(int i=1;i<count;i++) {
//			int j=i-1;
//			Employee key = ;
//			
//			while(j>=0 && arr[j].getSal()>key.getSal()) {
//				arr[j+1]=arr[j];
//				j--;
//			}
//			arr[j+1]=key;
//		}
//		
		if(count>=arr.length) {
			System.out.println("Array is full cannot insert.");
			return;
		}
		int i = count-1;
		
		while(i>=0 && arr[i].getSal()>e.getSal()) {
			arr[i+1]=arr[i];
			i--;
		}
		arr[i+1]=e;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", ename=" + ename + ", sal=" + sal + ", count=" + count + ", arr="
				+ Arrays.toString(arr) + "]";
	}
	
	
}
