/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.aplikasimanajemenkesehatan.aplikasimanajemenkesehatan;

import javax.swing.*;
import java.awt.*;

public class AplikasiManajemenKesehatan extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;

    JTextField txtNama, txtNik, txtTanggal, txtTelepon;
    JTextArea txtAlamat;
    JComboBox<String> cbGender;

    JLabel lblNama, lblNik, lblTanggal;
    JLabel lblGender, lblTelepon, lblAlamat;

    public AplikasiManajemenKesehatan() {

        setTitle("Aplikasi Manajemen Kesehatan");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(halamanRegistrasi(), "registrasi");
        mainPanel.add(halamanBeranda(), "beranda");

        add(mainPanel);

        cardLayout.show(mainPanel, "registrasi");
    }
    private JPanel halamanRegistrasi() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel judul = new JLabel(
            "REGISTRASI DATA PASIEN",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(judul, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 15));

        txtNama = new JTextField();
        txtNik = new JTextField();
        txtTanggal = new JTextField();

        cbGender = new JComboBox<>(
            new String[]{"Laki-laki", "Perempuan"}
        );

        txtTelepon = new JTextField();
        txtAlamat = new JTextArea(3, 20);

        form.add(new JLabel("Nama Lengkap"));
        form.add(txtNama);

        form.add(new JLabel("NIK"));
        form.add(txtNik);

        form.add(new JLabel("Tanggal Lahir"));
        form.add(txtTanggal);

        form.add(new JLabel("Jenis Kelamin"));
        form.add(cbGender);

        form.add(new JLabel("Nomor Telepon"));
        form.add(txtTelepon);

        form.add(new JLabel("Alamat"));
        form.add(new JScrollPane(txtAlamat));

        panel.add(form, BorderLayout.CENTER);

        JButton btnDaftar = new JButton("REGISTRASI");
        btnDaftar.setFont(new Font("Arial", Font.BOLD, 14));

        btnDaftar.addActionListener(e -> prosesRegistrasi());

        JPanel bawah = new JPanel();
        bawah.add(btnDaftar);

        panel.add(bawah, BorderLayout.SOUTH);

        return panel;
    }
    private void prosesRegistrasi() {

        String nama = txtNama.getText().trim();
        String nik = txtNik.getText().trim();
        String tanggal = txtTanggal.getText().trim();
        String gender = cbGender.getSelectedItem().toString();
        String telepon = txtTelepon.getText().trim();
        String alamat = txtAlamat.getText().trim();

        if (nama.isEmpty() || nik.isEmpty()
                || tanggal.isEmpty() || telepon.isEmpty()
                || alamat.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Harap lengkapi semua biodata!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }
        lblNama.setText(nama);
        lblNik.setText(nik);
        lblTanggal.setText(tanggal);
        lblGender.setText(gender);
        lblTelepon.setText(telepon);
        lblAlamat.setText(alamat);

        JOptionPane.showMessageDialog(
            this,
            "Registrasi berhasil!"
        );

        cardLayout.show(mainPanel, "beranda");
    }
    private JPanel halamanBeranda() {

        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel judul = new JLabel(
            "BERANDA MANAJEMEN KESEHATAN",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(judul, BorderLayout.NORTH);

        JPanel biodata = new JPanel(new GridLayout(6, 2, 10, 20));

        lblNama = new JLabel("-");
        lblNik = new JLabel("-");
        lblTanggal = new JLabel("-");
        lblGender = new JLabel("-");
        lblTelepon = new JLabel("-");
        lblAlamat = new JLabel("-");

        biodata.add(new JLabel("Nama Lengkap"));
        biodata.add(lblNama);

        biodata.add(new JLabel("NIK"));
        biodata.add(lblNik);

        biodata.add(new JLabel("Tanggal Lahir"));
        biodata.add(lblTanggal);

        biodata.add(new JLabel("Jenis Kelamin"));
        biodata.add(lblGender);

        biodata.add(new JLabel("Nomor Telepon"));
        biodata.add(lblTelepon);

        biodata.add(new JLabel("Alamat"));
        biodata.add(lblAlamat);

        panel.add(biodata, BorderLayout.CENTER);

        JButton btnEdit = new JButton("EDIT BIODATA");

        btnEdit.addActionListener(e -> {
            cardLayout.show(mainPanel, "registrasi");
        });

        JPanel bawah = new JPanel();
        bawah.add(btnEdit);

        panel.add(bawah, BorderLayout.SOUTH);

        return panel;
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AplikasiManajemenKesehatan().setVisible(true);
        });

    }
}
