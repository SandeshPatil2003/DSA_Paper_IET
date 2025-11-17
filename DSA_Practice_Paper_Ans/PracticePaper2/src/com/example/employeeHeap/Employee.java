package com.example.employeeHeap;

public class Employee {
    private int empId;
    private String ename;
    private double sal;

    public Employee(int empId, String ename, double sal) {
        this.empId = empId;
        this.ename = ename;
        this.sal = sal;
    }

    public double getSal() {
        return sal;
    }

    @Override
    public String toString() {
        return empId + " - " + ename + " - " + sal;
    }
}
