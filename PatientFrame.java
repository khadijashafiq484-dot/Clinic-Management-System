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
public class PatientFrame extends JFrame {

    ArrayList<Patient> patients;
    JTextArea area;

    public PatientFrame() {

        patients = FileManager.loadData("patients.dat");

        // Frame Settings
        setTitle("Patient Module");
        setSize(700, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeUtil.backgroundColor);

        // Title
        JLabel title = new JLabel("Patient Management");
        title.setBounds(180, 20, 350, 40);
        title.setFont(ThemeUtil.titleFont);
        title.setForeground(Color.WHITE);
        add(title);

        // Labels
        JLabel idLabel = new JLabel("Patient ID");
        idLabel.setBounds(50, 100, 100, 30);
        idLabel.setForeground(Color.WHITE);
        add(idLabel);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 150, 100, 30);
        nameLabel.setForeground(Color.WHITE);
        add(nameLabel);

        JLabel ageLabel = new JLabel("Age");
        ageLabel.setBounds(50, 200, 100, 30);
        ageLabel.setForeground(Color.WHITE);
        add(ageLabel);

        JLabel diseaseLabel = new JLabel("Disease");
        diseaseLabel.setBounds(50, 250, 100, 30);
        diseaseLabel.setForeground(Color.WHITE);
        add(diseaseLabel);

        // Text Fields
        JTextField idField = new JTextField();
        idField.setBounds(170, 100, 180, 30);
        idField.setBackground(ThemeUtil.fieldColor);
        add(idField);

        JTextField nameField = new JTextField();
        nameField.setBounds(170, 150, 180, 30);
        nameField.setBackground(ThemeUtil.fieldColor);
        add(nameField);

        JTextField ageField = new JTextField();
        ageField.setBounds(170, 200, 180, 30);
        ageField.setBackground(ThemeUtil.fieldColor);
        add(ageField);

        JTextField diseaseField = new JTextField();
        diseaseField.setBounds(170, 250, 180, 30);
        diseaseField.setBackground(ThemeUtil.fieldColor);
        add(diseaseField);

        // Buttons
        JButton addBtn = new JButton("Add");
        addBtn.setBounds(430, 100, 180, 40);
        styleButton(addBtn);
        add(addBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(430, 150, 180, 40);
        styleButton(viewBtn);
        add(viewBtn);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(430, 200, 180, 40);
        styleButton(searchBtn);
        add(searchBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(430, 250, 180, 40);
        styleButton(deleteBtn);
        add(deleteBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(430, 300, 180, 40);
        styleButton(updateBtn);
        add(updateBtn);

        // Back Button
        JButton backBtn = new JButton("Back");
        backBtn.setBounds(430, 350, 180, 40);
        styleButton(backBtn);
        add(backBtn);

        // Display Area
        area = new JTextArea();
        area.setBackground(Color.WHITE);

        JScrollPane pane = new JScrollPane(area);
        pane.setBounds(50, 420, 560, 170);
        add(pane);

        // ADD
        addBtn.addActionListener(e -> {

            Patient p = new Patient(
                    idField.getText(),
                    nameField.getText(),
                    ageField.getText(),
                    diseaseField.getText()
            );

            patients.add(p);
            FileManager.saveData(patients, "patients.dat");

            JOptionPane.showMessageDialog(this,
                    "Patient Added");

            idField.setText("");
            nameField.setText("");
            ageField.setText("");
            diseaseField.setText("");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Patient p : patients) {
                area.append(p + "\n");
            }
        });

        // SEARCH
        searchBtn.addActionListener(e -> {

            String id = JOptionPane.showInputDialog(
                    "Enter Patient ID"
            );

            if (id == null) return;

            area.setText("");
            boolean found = false;

            for (Patient p : patients) {

                if (p.getId().equals(id)) {
                    area.append(p + "\n");
                    found = true;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this,
                        "No Such ID Found");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            String id = JOptionPane.showInputDialog(
                    "Enter Patient ID to Update"
            );

            if (id == null) return;

            boolean found = false;

            for (Patient p : patients) {

                if (p.getId().equals(id)) {

                    String newName = JOptionPane.showInputDialog("Enter New Name");
                    String newAge = JOptionPane.showInputDialog("Enter New Age");
                    String newDisease = JOptionPane.showInputDialog("Enter New Disease");

                    p.setName(newName);
                    p.setAge(newAge);
                    p.setDisease(newDisease);

                    found = true;
                    break;
                }
            }

            if (found) {

                FileManager.saveData(patients,
                        "patients.dat");

                JOptionPane.showMessageDialog(this,
                        "Patient Updated");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No Such ID Found");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            String id = JOptionPane.showInputDialog(
                    "Enter Patient ID"
            );

            if (id == null) return;

            boolean removed = patients.removeIf(
                    p -> p.getId().equals(id)
            );

            if (removed) {

                FileManager.saveData(patients,
                        "patients.dat");

                JOptionPane.showMessageDialog(this,
                        "Deleted Successfully");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No Such ID Found");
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