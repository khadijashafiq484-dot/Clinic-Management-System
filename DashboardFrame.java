/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Riyo
 */
public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Dashboard");

        setSize(700,700);

        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        // NAVY BACKGROUND
        getContentPane().setBackground(
                new Color(52, 73, 94));

        // TITLE
        JLabel title =
                new JLabel("Clinic Management Dashboard");

        title.setBounds(120,40,500,50);

        title.setFont(
                new Font("Arial",
                Font.BOLD,
                32));

        title.setForeground(Color.WHITE);

        add(title);

        // BUTTON FONT
        Font btnFont =
                new Font("Arial",
                Font.BOLD,
                18);

        // COLORS
        Color buttonColor =
                new Color(93, 109, 126);

        Color textColor =
                Color.WHITE;

        // PATIENT BUTTON
        JButton patientBtn =
                new JButton("Patient Module");
  

        patientBtn.setBounds(200,130,300,50);

        patientBtn.setFont(btnFont);

        patientBtn.setBackground(buttonColor);

        patientBtn.setForeground(textColor);

        patientBtn.setFocusPainted(false);

        add(patientBtn);
        
        // DOCTOR BUTTON
        JButton doctorBtn =
                new JButton("Doctor Module");

        doctorBtn.setBounds(200,210,300,50);

        doctorBtn.setFont(btnFont);

        doctorBtn.setBackground(buttonColor);

        doctorBtn.setForeground(textColor);

        doctorBtn.setFocusPainted(false);

        add(doctorBtn);

        // APPOINTMENT BUTTON
        JButton appointmentBtn =
                new JButton("Appointment Module");

        appointmentBtn.setBounds(200,290,300,50);

        appointmentBtn.setFont(btnFont);

        appointmentBtn.setBackground(buttonColor);

        appointmentBtn.setForeground(textColor);

        appointmentBtn.setFocusPainted(false);

        add(appointmentBtn);

        // MEDICAL RECORD BUTTON
        JButton medicalBtn =
                new JButton("Medical Records");

        medicalBtn.setBounds(200,370,300,50);

        medicalBtn.setFont(btnFont);

        medicalBtn.setBackground(buttonColor);

        medicalBtn.setForeground(textColor);

        medicalBtn.setFocusPainted(false);

        add(medicalBtn);

        // BILLING BUTTON
        JButton billingBtn =
                new JButton("Billing Module");

        billingBtn.setBounds(200,450,300,50);

        billingBtn.setFont(btnFont);

        billingBtn.setBackground(buttonColor);

        billingBtn.setForeground(textColor);

        billingBtn.setFocusPainted(false);

        add(billingBtn);

        // SHOW SAVED DATA BUTTON
        JButton savedBtn =
                new JButton("Show Saved Data");

        savedBtn.setBounds(200,530,300,50);

        savedBtn.setFont(btnFont);

        savedBtn.setBackground(buttonColor);

        savedBtn.setForeground(textColor);

        savedBtn.setFocusPainted(false);

        add(savedBtn);

        // ACTION LISTENERS

        patientBtn.addActionListener(
                e -> new PatientFrame().setVisible(true));

        doctorBtn.addActionListener(
                e -> new DoctorFrame().setVisible(true));

        appointmentBtn.addActionListener(
                e -> new AppointmentFrame().setVisible(true));

        medicalBtn.addActionListener(
                e -> new MedicalRecordFrame().setVisible(true));

        billingBtn.addActionListener(
                e -> new BillingFrame().setVisible(true));

        savedBtn.addActionListener(
                e -> new ShowSavedDataFrame().setVisible(true));
    }
}