/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicmanagementsystem;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author Riyo
 */
public class FileManager {

    public static void saveData(ArrayList list,
                                String fileName) {

        try {

            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream(fileName));

            oos.writeObject(list);

            oos.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static ArrayList loadData(String fileName) {

        ArrayList list = new ArrayList();

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream(fileName));

            list = (ArrayList) ois.readObject();

            ois.close();

        } catch (Exception e) {

            System.out.println("No previous data found.");
        }

        return list;
    }
}

