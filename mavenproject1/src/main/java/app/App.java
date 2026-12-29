/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import controller.Controller;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import model.MahasiswaDAB;
import view.FromMahasiswa;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MahasiswaDAB dao = new MahasiswaDAB();
            FromMahasiswa view = new FromMahasiswa();
            new Controller(view, dao);

            JFrame frame = new JFrame("Data Mahasiswa");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(view);
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}