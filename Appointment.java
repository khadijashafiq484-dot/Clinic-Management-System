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
public class Appointment implements Serializable {

    private String patientId;
    private String doctorId;
    private String date;

    public Appointment(String patientId,
                       String doctorId,
                       String date) {

        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public String getPatientId() {
        return patientId;
    }
    public void setDoctorId(String doctorId) {
    this.doctorId = doctorId;
}

    public void setDate(String date) {
    this.date = date;
}

    @Override
    public String toString() {

        return "Patient ID: " + patientId +
                "\nDoctor ID: " + doctorId +
                "\nDate: " + date +
                "\n----------------------";
    }
}