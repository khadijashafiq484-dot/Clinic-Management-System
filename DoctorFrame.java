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
import javax.swing.*;
import java.util.ArrayList;
import java.awt.*;

public class DoctorFrame extends JFrame {

    ArrayList<Doctor> doctors;
    JTextArea area;

    public DoctorFrame() {

        doctors = FileManager.loadData("doctors.dat");

        // Frame Settings
        setTitle("Doctor Module");
        setSize(700, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeUtil.backgroundColor);

        // Title
        JLabel title = new JLabel("Doctor Management");
        title.setBounds(180, 20, 350, 40);
        title.setFont(ThemeUtil.titleFont);
        title.setForeground(Color.WHITE);
        add(title);

        // Labels
        JLabel idLabel = new JLabel("Doctor ID");
        idLabel.setBounds(50, 100, 100, 30);
        idLabel.setForeground(Color.WHITE);
        add(idLabel);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 150, 100, 30);
        nameLabel.setForeground(Color.WHITE);
        add(nameLabel);

        JLabel specLabel = new JLabel("Specialization");
        specLabel.setBounds(50, 200, 100, 30);
        specLabel.setForeground(Color.WHITE);
        add(specLabel);

        // Text Fields
        JTextField idField = new JTextField();
        idField.setBounds(170, 100, 180, 30);
        idField.setBackground(ThemeUtil.fieldColor);
        add(idField);

        JTextField nameField = new JTextField();
        nameField.setBounds(170, 150, 180, 30);
        nameField.setBackground(ThemeUtil.fieldColor);
        add(nameField);

        JTextField specField = new JTextField();
        specField.setBounds(170, 200, 180, 30);
        specField.setBackground(ThemeUtil.fieldColor);
        add(specField);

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

            Doctor d = new Doctor(
                    idField.getText(),
                    nameField.getText(),
                    specField.getText()
            );

            doctors.add(d);
            FileManager.saveData(doctors, "doctors.dat");

            JOptionPane.showMessageDialog(this,
                    "Doctor Added");

            idField.setText("");
            nameField.setText("");
            specField.setText("");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Doctor d : doctors) {
                area.append(d + "\n");
            }
        });

        // SEARCH
        searchBtn.addActionListener(e -> {

            String id = JOptionPane.showInputDialog(
                    "Enter Doctor ID"
            );

            if (id == null) return;

            area.setText("");
            boolean found = false;

            for (Doctor d : doctors) {

                if (d.getId().equals(id)) {
                    area.append(d + "\n");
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
                    "Enter Doctor ID to Update"
            );

            if (id == null) return;

            boolean found = false;

            for (Doctor d : doctors) {

                if (d.getId().equals(id)) {

                    String newName = JOptionPane.showInputDialog("Enter New Name");
                    String newSpec = JOptionPane.showInputDialog("Enter New Specialization");

                    d.setName(newName);
                    d.setSpecialization(newSpec);

                    found = true;
                    break;
                }
            }

            if (found) {

                FileManager.saveData(doctors,
                        "doctors.dat");

                JOptionPane.showMessageDialog(this,
                        "Doctor Updated");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No Such ID Found");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            String id = JOptionPane.showInputDialog(
                    "Enter Doctor ID"
            );

            if (id == null) return;

            boolean removed = doctors.removeIf(
                    d -> d.getId().equals(id)
            );

            if (removed) {

                FileManager.saveData(doctors,
                        "doctors.dat");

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