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
public class AppointmentFrame extends JFrame {

    ArrayList<Appointment> appointments;
    JTextArea area;

    public AppointmentFrame() {

        appointments = FileManager.loadData("appointments.dat");

        setTitle("Appointment Module");
        setSize(700, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeUtil.backgroundColor);

        JLabel title = new JLabel("Appointment Management");
        title.setBounds(160, 20, 400, 40);
        title.setFont(ThemeUtil.titleFont);
        title.setForeground(Color.WHITE);
        add(title);

        JLabel patientLabel = new JLabel("Patient ID");
        patientLabel.setBounds(50, 120, 100, 30);
        patientLabel.setForeground(Color.WHITE);
        add(patientLabel);

        JTextField patientField = new JTextField();
        patientField.setBounds(170, 120, 180, 30);
        patientField.setBackground(ThemeUtil.fieldColor);
        add(patientField);

        JLabel doctorLabel = new JLabel("Doctor ID");
        doctorLabel.setBounds(50, 180, 100, 30);
        doctorLabel.setForeground(Color.WHITE);
        add(doctorLabel);

        JTextField doctorField = new JTextField();
        doctorField.setBounds(170, 180, 180, 30);
        doctorField.setBackground(ThemeUtil.fieldColor);
        add(doctorField);

        JLabel dateLabel = new JLabel("Date");
        dateLabel.setBounds(50, 240, 100, 30);
        dateLabel.setForeground(Color.WHITE);
        add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(170, 240, 180, 30);
        dateField.setBackground(ThemeUtil.fieldColor);
        add(dateField);

        JButton addBtn = new JButton("Schedule");
        addBtn.setBounds(430, 120, 180, 40);
        styleButton(addBtn);
        add(addBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(430, 180, 180, 40);
        styleButton(viewBtn);
        add(viewBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(430, 240, 180, 40);
        styleButton(deleteBtn);
        add(deleteBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(430, 300, 180, 40);
        styleButton(updateBtn);
        add(updateBtn);

        // Back Button
        JButton backBtn = new JButton("Back");
        backBtn.setBounds(430, 360, 180, 40);
        styleButton(backBtn);
        add(backBtn);

        area = new JTextArea();
        area.setBackground(Color.WHITE);

        JScrollPane pane = new JScrollPane(area);
        pane.setBounds(50, 430, 560, 150);
        add(pane);

        // SCHEDULE
        addBtn.addActionListener(e -> {

            Appointment a = new Appointment(
                    patientField.getText(),
                    doctorField.getText(),
                    dateField.getText()
            );

            appointments.add(a);

            FileManager.saveData(
                    appointments,
                    "appointments.dat"
            );

            JOptionPane.showMessageDialog(this,
                    "Appointment Scheduled");

            patientField.setText("");
            doctorField.setText("");
            dateField.setText("");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Appointment a : appointments) {
                area.append(a + "\n");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            String patientId = JOptionPane.showInputDialog(
                    "Enter Patient ID"
            );

            if (patientId == null) return;

            boolean found = false;

            for (Appointment a : appointments) {

                if (a.getPatientId().equals(patientId)) {

                    String newDoctor =
                            JOptionPane.showInputDialog(
                                    "Enter New Doctor ID"
                            );

                    String newDate =
                            JOptionPane.showInputDialog(
                                    "Enter New Date"
                            );

                    a.setDoctorId(newDoctor);
                    a.setDate(newDate);

                    found = true;
                    break;
                }
            }

            if (found) {

                FileManager.saveData(
                        appointments,
                        "appointments.dat"
                );

                JOptionPane.showMessageDialog(this,
                        "Appointment Updated");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No Such ID Found");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            String patientId =
                    JOptionPane.showInputDialog(
                            "Enter Patient ID to Delete Appointment"
                    );

            if (patientId == null) return;

            boolean removed = appointments.removeIf(
                    a -> a.getPatientId().equals(patientId)
            );

            if (removed) {

                FileManager.saveData(
                        appointments,
                        "appointments.dat"
                );

                JOptionPane.showMessageDialog(this,
                        "Appointment Deleted");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No Such Appointment Found");
            }
        });

        // BACK TO DASHBOARD
        backBtn.addActionListener(e -> {

            new DashboardFrame().setVisible(true);

            dispose();
        });

        setVisible(true);
    }

    void styleButton(JButton btn) {

        btn.setBackground(ThemeUtil.buttonColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(ThemeUtil.buttonFont);
    }
}