/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import view.FromMahasiswa;
import model.Mahasiswa;
import model.MahasiswaDAB;

public class Controller {
    private final FromMahasiswa view;
    private final MahasiswaDAB dao;
    
    public Controller(FromMahasiswa view, MahasiswaDAB dao){
        this.view =view;
        this.dao=dao;
        
        this.view.getBtnTambah().addActionListener(e -> simpanData());
        this.view.getBtnEdit().addActionListener(e -> ubahData());
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnClear().addActionListener(e -> kosongkanForm());
        
        this.view.getTblMahasiswa().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });
        
        tampilkanData();
        kosongkanForm();
          
    }
    
    private void kosongkanForm() {
        view.getTxNim().setEditable(true);
        view.getTxNim().setText("");
        view.getTxNama().setText("");
        view.getCbJurusan().setSelectedIndex(0);
        view.getTxAlamat().setText("");
    }
    
    private void tampilkanData() {
        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.addColumn("No");
        tableModel.addColumn("NIM");
        tableModel.addColumn("Nama");
        tableModel.addColumn("Jurusan");
        tableModel.addColumn("Alamat");

        try {
            List<Mahasiswa> daftarMhs = dao.getAll();
            int no = 1;
            for (Mahasiswa mhs : daftarMhs) {
                tableModel.addRow(new Object[]{
                    no++,
                    mhs.getNim(),
                    mhs.getNama(),
                    mhs.getJurusan(),
                    mhs.getAlamat()
                });
            }
            view.getTblMahasiswa().setModel(tableModel);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void simpanData() {
        if (view.getTxNim().getText().isEmpty() || view.getTxNama().getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "NIM dan Nama wajib diisi!");
            return;
        }

        try {
            Mahasiswa mhs = new Mahasiswa();
            mhs.setNim(view.getTxNim().getText());
            mhs.setNama(view.getTxNama().getText());
            mhs.setJurusan(view.getCbJurusan().getSelectedItem().toString());
            mhs.setAlamat(view.getTxAlamat().getText());

            dao.insert(mhs);
            JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
            tampilkanData();
            kosongkanForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal menyimpan data: " + e.getMessage());
        }
    }
    
    private void isiFormDariTabel() {
        int baris = view.getTblMahasiswa().getSelectedRow();
        if (baris != -1) {
            view.getTxNim().setText(view.getTblMahasiswa().getValueAt(baris, 1).toString());
            view.getTxNim().setEditable(false); // Kunci NIM agar Primary Key tidak diubah
            view.getTxNama().setText(view.getTblMahasiswa().getValueAt(baris, 2).toString());
            view.getCbJurusan().setSelectedItem(view.getTblMahasiswa().getValueAt(baris, 3).toString());
            view.getTxAlamat().setText(view.getTblMahasiswa().getValueAt(baris, 4).toString());
        }
    }
    
    private void ubahData() {
        try {
            Mahasiswa mhs = new Mahasiswa();
            mhs.setNim(view.getTxNim().getText());
            mhs.setNama(view.getTxNama().getText());
            mhs.setJurusan(view.getCbJurusan().getSelectedItem().toString());
            mhs.setAlamat(view.getTxAlamat().getText());

            dao.update(mhs);
            JOptionPane.showMessageDialog(view, "Data berhasil diubah!");
            tampilkanData();
            kosongkanForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal mengubah data: " + e.getMessage());
        }
    }
    
    
    private void hapusData() {
        String nim = view.getTxNim().getText();
        if (nim.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pada tabel terlebih dahulu!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus NIM " + nim + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                dao.delete(nim);
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
                tampilkanData();
                kosongkanForm();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(view, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }
    
   
}