package com.employee.main;

import com.employee.sort.Employee;

public class TestEmployeeMain {
	
	public static void main(String args[]) {
		
		Employee e  = new Employee();
	
	    
	   System.out.println("---------------------org Array of 15 emp--------------------------");
	 //  System.out.println();
	   e.diaplayEmpArray();
	   
	   System.out.println("------------Bubble sort array of 15 emp---------------------------");
	  // System.out.println();
	   
	  
	    e.bubbleSortEmpArray();
	    
	    e.diaplayEmpArray();
	    
	    System.out.println("------------------------Adding 5 employeest-------------------------");
	   
	    
	    System.out.println("Enter 5 employees data");
	    
	    for(int i=0;i<5;i++) {
	    	System.out.println("--Enter employee data---");
	    	e.addEmployee();
	    }
	  
	    
	    System.out.println("------------------------Array after adding 5 emp by insertion sort-------------------------");
	    e.diaplayEmpArray();
	    
	    
	    System.out.println("----------------------------------------------------------");
	    
	}

}
