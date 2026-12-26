/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tr3;

/**
 *
 * @author Ahmad
 */
public class Student extends Person{
    private String id;
    private int marks[];

    public Student(String id, int[] marks, String name, int ssn) {
        super(name, ssn);
        setId(id);
        setMarks(marks);
    }

    public String getId() {
        return id;
    }

    public int[] getMarks() {
        if(marks != null){
        return  marks;
        }
        else{
            throw new IllegalArgumentException("marks is null");
        }
    }  
    

    public void setId(String id) {
        if(Integer.parseInt(id) <= 0){
            throw new IllegalArgumentException("id must be positive value");
        }
        this.id = id;
    }

    public void setMarks(int[] marks) {
        if(marks != null && marks.length == 3 ){
           this.marks = marks;
        }
        else{
            throw new IllegalArgumentException("marks is null");
        }
        
    }
   

    @Override
    public String toString() {
        String str ="";
        for(int i=0; i<marks.length; i++){
            str += marks[i] + " ";
        }
        return "Student:" + "\n" + super.toString() + "\nid=" + id + "\n" + str ;
                
           
    }

    @Override
    public double calc() {
        double sum =0;
        double count =0;
        for(int i=0; i<marks.length; i++){
            count++;
            sum += marks[i];
        }
        
        return sum/count;
        
    }
    

    
   
}
