/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tr3;

/**
 *
 * @author Ahmad
 */
public class Employee extends Person{
   private double salary,tax;

    public Employee(double salary, String name, int ssn) {
        super(name, ssn);
        setSalary(salary);
    }

    @Override
    public double calc() {
        return salary - (salary * tax);
    }

    

    public double getSalary() {
        return salary;
    }

    public double getTax() {
        return tax;
    }

    public void setSalary(double salary) {
        if(salary < 2000){
            throw new IllegalArgumentException("salary must be gretar than 2000!");
        }
        this.salary = salary;
    }

    public void setTax(double tax) {
        if(tax <= 0.0){
            throw new IllegalArgumentException("TAX must be gretar than zero!");
        }
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "Employee:" + "\n" + super.toString()+ "\nsalary=" + salary + "\ntax=" + tax ;
    }
    
   
}
