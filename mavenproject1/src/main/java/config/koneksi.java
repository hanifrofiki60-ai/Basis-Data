/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author lenovo slim3
 */
public class koneksi {
    private static Connection koneksi;
    public static Connection getKoneksi(){
    try{
        String url="jdbc:mysql://localhost:3306/db_kampus";
        String user="root";
        String pass="";
        
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        koneksi =DriverManager.getConnection(url, user, pass);
    }catch (SQLException e){
        JOptionPane.showMessageDialog(null,"koneksi gagal"+ e.getMessage());
    }
    return koneksi;
    }
}