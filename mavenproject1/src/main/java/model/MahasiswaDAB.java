/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.koneksi;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MahasiswaDAB {
    public void insert(Mahasiswa mhs) throws SQLException{
        String sql="INSERT INTO mahasiswa (nim, nama, jurusan, alamat) VALUES (?,?,?,?)";
        try(Connection conn=koneksi.getKoneksi();
                PreparedStatement pst=conn.prepareStatement(sql)){
            pst.setString(1, mhs.getNim());
            pst.setString(2, mhs.getNama());
            pst.setString(3, mhs.getJurusan());
            pst.setString(4, mhs.getAlamat());
            pst.executeUpdate();
        }
    }
    
    public List<Mahasiswa>getAll()throws SQLException{
        List<Mahasiswa> listMhs=new ArrayList<>();
        String sql="SELECT * FROM mahasiswa";
        try (Connection conn =koneksi.getKoneksi();
                Statement stmt=conn.createStatement();
                ResultSet rs =stmt.executeQuery(sql)){
            while(rs.next()){
                Mahasiswa mhs=new Mahasiswa();
                mhs.setNim(rs.getString("nim"));
                mhs.setNama(rs.getString("nama"));
                mhs.setJurusan(rs.getString("jurusan"));
                mhs.setAlamat(rs.getString("alamat"));
                listMhs.add(mhs); 
            }
        }
        return listMhs;
    }
    
    public void update(Mahasiswa mhs) throws SQLException{
        String sql ="UPDATE mahasiswa SET nama=?, jurusan=?, alamat=? WHERE nim=?";
        try (Connection conn =koneksi.getKoneksi();
                PreparedStatement pst=conn.prepareStatement(sql)){
            pst.setString(1, mhs.getNama());
            pst.setString(2, mhs.getJurusan());
            pst.setString(3, mhs.getAlamat());
            pst.setString(4, mhs.getNim());
            pst.executeUpdate();
        }
    }
    
    public void delete(String nim) throws SQLException{
        String sql="DELETE FROM mahasiswa WHERE nim=?";
        try(Connection conn=koneksi.getKoneksi();
                PreparedStatement pst=conn.prepareStatement(sql)){
            pst.setString(1, nim);
            pst.executeUpdate();
        }
    }
    
}