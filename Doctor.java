/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;

/**
 *
 * @author Riyo
 */
public class Doctor extends Person {

    private String specialization;

    public Doctor(String id,
                  String name,
                  String specialization) {

        super(id, name);

        this.specialization = specialization;
    }
    
    public void setName(String name) {
    this.name = name;
}

    public void setSpecialization(String specialization) {
    this.specialization = specialization;
}

    @Override
    public String toString() {

        return "Doctor ID: " + id +
                "\nName: " + name +
                "\nSpecialization: " + specialization +
                "\n----------------------";
    }
}
