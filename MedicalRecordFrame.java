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
public class MedicalRecordFrame extends JFrame {

    ArrayList<MedicalRecord> records;
    JTextArea area;

    public MedicalRecordFrame() {

        records = FileManager.loadData("records.dat");

        setTitle("Medical Records");
        setSize(700, 650);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(
                ThemeUtil.backgroundColor);

        JLabel title = new JLabel("Medical Records");
        title.setBounds(200, 20, 300, 40);
        title.setFont(ThemeUtil.titleFont);
        title.setForeground(Color.WHITE);
        add(title);

        JLabel patientLabel = new JLabel("Patient ID");
        patientLabel.setBounds(50, 120, 100, 30);
        patientLabel.setForeground(Color.WHITE);
        add(patientLabel);

        JTextField patientField = new JTextField();
        patientField.setBounds(170, 120, 180, 30);
        patientField.setBackground(
                ThemeUtil.fieldColor);
        add(patientField);

        JLabel notesLabel = new JLabel("Notes");
        notesLabel.setBounds(50, 180, 100, 30);
        notesLabel.setForeground(Color.WHITE);
        add(notesLabel);

        JTextField notesField = new JTextField();
        notesField.setBounds(170, 180, 180, 30);
        notesField.setBackground(
                ThemeUtil.fieldColor);
        add(notesField);

        JButton addBtn = new JButton("Add Record");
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

        // ADD
        addBtn.addActionListener(e -> {

            MedicalRecord r = new MedicalRecord(
                    patientField.getText(),
                    notesField.getText()
            );

            records.add(r);

            FileManager.saveData(
                    records,
                    "records.dat"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Record Added"
            );

            patientField.setText("");
            notesField.setText("");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (MedicalRecord r : records) {
                area.append(r + "\n");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            String patientId = JOptionPane.showInputDialog(
                    "Enter Patient ID"
            );

            if (patientId == null) return;

            boolean found = false;

            for (MedicalRecord r : records) {

                if (r.getPatientId().equals(patientId)) {

                    String newNotes =
                            JOptionPane.showInputDialog(
                                    "Enter New Notes"
                            );

                    r.setNotes(newNotes);

                    found = true;
                    break;
                }
            }

            if (found) {

                FileManager.saveData(
                        records,
                        "records.dat"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Record Updated"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No Such ID Found"
                );
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            String patientId =
                    JOptionPane.showInputDialog(
                            "Enter Patient ID"
                    );

            if (patientId == null) return;

            boolean removed = records.removeIf(
                    r -> r.getPatientId().equals(patientId)
            );

            if (removed) {

                FileManager.saveData(
                        records,
                        "records.dat"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Deleted Successfully"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No Such ID Found"
                );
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

        btn.setBackground(
                ThemeUtil.buttonColor);

        btn.setForeground(Color.WHITE);

        btn.setFont(
                ThemeUtil.buttonFont);
    }
}