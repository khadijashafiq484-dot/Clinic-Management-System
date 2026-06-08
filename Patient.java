/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;

/**
 *
 * @author Riyo
 */
public class Patient extends Person {

    private String age;
    private String disease;

    public Patient(String id,
                   String name,
                   String age,
                   String disease) {

        super(id, name);

        this.age = age;
        this.disease = disease;
    }
    
    public void setName(String name) {
    this.name = name;
}

    public void setAge(String age) {
    this.age = age;
}

    public void setDisease(String disease) {
    this.disease = disease;
}

    @Override
    public String toString() {

        return "Patient ID: " + id +
                "\nName: " + name +
                "\nAge: " + age +
                "\nDisease: " + disease +
                "\n----------------------";
    }
}
