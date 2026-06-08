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
public class BillingFrame extends JFrame {

    ArrayList<Bill> bills;

    JTextArea area;

    public BillingFrame() {

        bills =
                FileManager.loadData("bills.dat");

        setTitle("Billing Module");

        setSize(700, 650);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(
                ThemeUtil.backgroundColor);

        JLabel title =
                new JLabel("Billing System");

        title.setBounds(220, 20, 300, 40);

        title.setFont(ThemeUtil.titleFont);

        title.setForeground(Color.WHITE);

        add(title);

        JLabel nameLabel =
                new JLabel("Patient Name");

        nameLabel.setBounds(50, 120, 120, 30);

        nameLabel.setForeground(Color.WHITE);

        add(nameLabel);

        JTextField nameField =
                new JTextField();

        nameField.setBounds(180, 120, 180, 30);

        nameField.setBackground(
                ThemeUtil.fieldColor);

        add(nameField);

        JLabel amountLabel =
                new JLabel("Amount");

        amountLabel.setBounds(50, 180, 120, 30);

        amountLabel.setForeground(Color.WHITE);

        add(amountLabel);

        JTextField amountField =
                new JTextField();

        amountField.setBounds(180, 180, 180, 30);

        amountField.setBackground(
                ThemeUtil.fieldColor);

        add(amountField);

        JButton addBtn =
                new JButton("Generate Bill");

        addBtn.setBounds(430, 120, 180, 40);

        styleButton(addBtn);

        add(addBtn);

        JButton viewBtn =
                new JButton("View Bills");

        viewBtn.setBounds(430, 180, 180, 40);

        styleButton(viewBtn);

        add(viewBtn);

        JButton deleteBtn =
                new JButton("Delete Bills");

        deleteBtn.setBounds(430, 240, 180, 40);

        styleButton(deleteBtn);

        add(deleteBtn);

        // Back Button
        JButton backBtn =
                new JButton("Back");

        backBtn.setBounds(430, 300, 180, 40);

        styleButton(backBtn);

        add(backBtn);

        area = new JTextArea();

        area.setBackground(Color.WHITE);

        JScrollPane pane =
                new JScrollPane(area);

        pane.setBounds(50, 400, 560, 170);

        add(pane);

        // GENERATE BILL
        addBtn.addActionListener(e -> {

            Bill b =
                    new Bill(
                            nameField.getText(),
                            amountField.getText());

            bills.add(b);

            FileManager.saveData(
                    bills,
                    "bills.dat");

            JOptionPane.showMessageDialog(this,
                    "Bill Generated");

            nameField.setText("");
            amountField.setText("");
        });

        // VIEW BILLS
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Bill b : bills) {

                area.append(b + "\n");
            }
        });

        // DELETE BILL
        deleteBtn.addActionListener(e -> {

            String patientName =
                    JOptionPane.showInputDialog(
                            "Enter Patient Name"
                    );

            if (patientName == null) return;

            boolean removed = bills.removeIf(
                    b -> b.getPatientName().equals(patientName)
            );

            if (removed) {

                FileManager.saveData(
                        bills,
                        "bills.dat"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Deleted Successfully"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No Such Record Found"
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