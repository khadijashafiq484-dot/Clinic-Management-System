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
public class LoginFrame extends JFrame {

     public LoginFrame() {

        setTitle("Clinic Login");

        setSize(500,400);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(
                ThemeUtil.backgroundColor);

        JLabel title =
                new JLabel("Clinic Management System");

        title.setBounds(70,40,400,40);

        title.setFont(ThemeUtil.titleFont);

        title.setForeground(ThemeUtil.textColor);

        add(title);

        JLabel userLabel =
                new JLabel("Username");

        userLabel.setBounds(80,130,100,30);

        userLabel.setFont(ThemeUtil.labelFont);

        userLabel.setForeground(Color.WHITE);

        add(userLabel);

        JTextField userField =
                new JTextField();

        userField.setBounds(200,130,180,30);

        userField.setBackground(
                ThemeUtil.fieldColor);

        add(userField);

        JLabel passLabel =
                new JLabel("Password");

        passLabel.setBounds(80,190,100,30);

        passLabel.setFont(ThemeUtil.labelFont);

        passLabel.setForeground(Color.WHITE);

        add(passLabel);

        JPasswordField passField =
                new JPasswordField();

        passField.setBounds(200,190,180,30);

        passField.setBackground(
                ThemeUtil.fieldColor);

        add(passField);

        JButton loginBtn =
                new JButton("Login");

        loginBtn.setBounds(170,270,140,40);

        loginBtn.setBackground(
                ThemeUtil.buttonColor);

        loginBtn.setForeground(Color.WHITE);

        loginBtn.setFont(
                ThemeUtil.buttonFont);

        add(loginBtn);

        loginBtn.addActionListener(e -> {

            String user =
                    userField.getText();

            String pass =
                    passField.getText();

            if(user.equals("admin")
                    && pass.equals("1234")) {

                new DashboardFrame()
                        .setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Login");
            }
        });
     }
}
    