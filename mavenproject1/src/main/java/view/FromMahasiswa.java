/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FromMahasiswa extends JPanel {

    private final JTextField txNim = new JTextField(20);
    private final JTextField txNama = new JTextField(20);
    private final JTextField txAlamat = new JTextField(20);
    private final JComboBox<String> cbJurusan = new JComboBox<>(
            new String[]{"Teknik Informatika", "Sistem Informasi", "Manajemen", "Akuntansi"});
    private final JTable tblMahasiswa = new JTable(new DefaultTableModel(
            new String[]{"NIM", "Nama", "Jurusan", "Alamat"}, 0));
    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnEdit = new JButton("Edit");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnClear = new JButton("Clear");

    public FromMahasiswa() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("NIM"));
        form.add(txNim);
        form.add(new JLabel("Nama"));
        form.add(txNama);
        form.add(new JLabel("Jurusan"));
        form.add(cbJurusan);
        form.add(new JLabel("Alamat"));
        form.add(txAlamat);

        JPanel tombol = new JPanel();
        tombol.add(btnTambah);
        tombol.add(btnEdit);
        tombol.add(btnHapus);
        tombol.add(btnClear);

        JPanel atas = new JPanel(new BorderLayout(5, 10));
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tblMahasiswa), BorderLayout.CENTER);
    }

    public JTextField getTxNim() { return txNim; }
    public JTextField getTxNama() { return txNama; }
    public JTextField getTxAlamat() { return txAlamat; }
    public JComboBox<String> getCbJurusan() { return cbJurusan; }
    public JTable getTblMahasiswa() { return tblMahasiswa; }
    public JButton getBtnTambah() { return btnTambah; }
    public JButton getBtnEdit() { return btnEdit; }
    public JButton getBtnHapus() { return btnHapus; }
    public JButton getBtnClear() { return btnClear; }
}

