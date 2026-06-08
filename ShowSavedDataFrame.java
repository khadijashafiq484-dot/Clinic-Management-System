/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;
import javax.swing.*;
import java.util.ArrayList;
import java.awt.*;
/**
 *
 * @author Riyo
 */
public class ShowSavedDataFrame extends JFrame {

    JTextArea area;

    public ShowSavedDataFrame() {

        setTitle("Saved Records");

        setSize(700, 650);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(
                ThemeUtil.backgroundColor);

        JLabel title =
                new JLabel("All Saved Data");

        title.setBounds(220, 20, 300, 40);

        title.setFont(ThemeUtil.titleFont);

        title.setForeground(Color.WHITE);

        add(title);

        area = new JTextArea();

        area.setBackground(Color.WHITE);

        JScrollPane pane =
                new JScrollPane(area);

        pane.setBounds(40, 100, 600, 400);

        add(pane);

        JButton loadBtn =
                new JButton("Load Records");

        loadBtn.setBounds(150, 530, 180, 40);

        loadBtn.setBackground(
                ThemeUtil.buttonColor);

        loadBtn.setForeground(Color.WHITE);

        loadBtn.setFont(
                ThemeUtil.buttonFont);

        add(loadBtn);

        // Back Button
        JButton backBtn =
                new JButton("Back");

        backBtn.setBounds(370, 530, 180, 40);

        backBtn.setBackground(
                ThemeUtil.buttonColor);

        backBtn.setForeground(Color.WHITE);

        backBtn.setFont(
                ThemeUtil.buttonFont);

        add(backBtn);

        // LOAD RECORDS
        loadBtn.addActionListener(e -> {

            area.setText("");

            ArrayList<Patient> patients =
                    FileManager.loadData("patients.dat");

            ArrayList<Doctor> doctors =
                    FileManager.loadData("doctors.dat");

            ArrayList<Appointment> appointments =
                    FileManager.loadData("appointments.dat");

            ArrayList<MedicalRecord> records =
                    FileManager.loadData("records.dat");

            ArrayList<Bill> bills =
                    FileManager.loadData("bills.dat");

            area.append("===== PATIENTS =====\n\n");

            for (Patient p : patients) {

                area.append(p + "\n");
            }

            area.append("\n\n===== DOCTORS =====\n\n");

            for (Doctor d : doctors) {

                area.append(d + "\n");
            }

            area.append("\n\n===== APPOINTMENTS =====\n\n");

            for (Appointment a : appointments) {

                area.append(a + "\n");
            }

            area.append("\n\n===== MEDICAL RECORDS =====\n\n");

            for (MedicalRecord r : records) {

                area.append(r + "\n");
            }

            area.append("\n\n===== BILLS =====\n\n");

            for (Bill b : bills) {

                area.append(b + "\n");
            }
        });

        // BACK TO DASHBOARD
        backBtn.addActionListener(e -> {

            new DashboardFrame().setVisible(true);

            dispose();
        });

        setVisible(true);
    }
}