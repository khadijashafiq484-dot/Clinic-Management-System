/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;
import java.io.Serializable;

/**
 *
 * @author Riyo
 */
public class Bill implements Serializable {

    private String patientName;
    private String amount;

    public Bill(String patientName, String amount) {
        this.patientName = patientName;
        this.amount = amount;
    }

    public String getPatientName() {
        return patientName;
    }

    @Override
    public String toString() {
        return "Patient Name: " + patientName +
               "\nAmount: " + amount +
               "\n----------------------";
    }
}