/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tr3;

/**
 *
 * @author Ahmad
 */
public abstract class Person implements Calculate{
    private String name;
    private int ssn;

    public Person(String name, int ssn) {
        setName(name);
        setSsn(ssn);
    }

    public String getName() {
        return name;
    }

    public int getSsn() {
        return ssn;
    }

    public void setName(String name) {
        if(name.isEmpty()){
            throw new IllegalArgumentException("name is Empty!");
        }
        this.name = name;
    }

    public void setSsn(int ssn) {
        if(ssn <= 0)
            throw new IllegalArgumentException("ssn must be positive value");
        this.ssn = ssn;
    }

    @Override
    public String toString() {
        return "name=" + name + "\nssn=" + ssn ;
    }
    
}
