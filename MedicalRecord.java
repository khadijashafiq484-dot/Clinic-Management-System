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
public class MedicalRecord implements Serializable {

    private String patientId;
    private String notes;

    public MedicalRecord(String patientId, String notes) {
        this.patientId = patientId;
        this.notes = notes;
    }

    public String getPatientId() {
        return patientId;
    }
    public void setNotes(String notes) {
    this.notes = notes;
}

    @Override
    public String toString() {
        return "Patient ID: " + patientId +
               "\nNotes: " + notes +
               "\n----------------------";
    }
}