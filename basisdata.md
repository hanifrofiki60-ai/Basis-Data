# Aplikasi Data Mahasiswa

## Ringkasan Studi Kasus

Kampus membutuhkan aplikasi desktop sederhana untuk mengelola data mahasiswa agar pencatatan lebih rapi dan mudah diubah. Aplikasi ini dibuat dengan Java Swing, memakai Maven dan database MySQL `db_kampus`, serta disusun dengan pola MVC (Model, View, Controller).

Data yang dikelola: **NIM, Nama, Jurusan, dan Alamat**.

## Daftar Fitur

- Menampilkan data mahasiswa dalam bentuk tabel.
- Menambah data mahasiswa.
- Mengubah (edit) data mahasiswa.
- Menghapus data mahasiswa.
- Mengosongkan form (Clear).
- Mengisi form otomatis saat baris tabel diklik.
- Menampilkan pesan jika koneksi database gagal.

## Struktur Folder

```
mavenproject1/
├── pom.xml
├── basisdata.md
├── db_kampus.sql
└── src/main/java/
    ├── app/
    │   └── App.java              (titik awal aplikasi)
    ├── config/
    │   └── koneksi.java          (koneksi database)
    ├── controller/
    │   └── Controller.java       (logika tombol dan tabel)
    ├── model/
    │   ├── Mahasiswa.java        (data mahasiswa)
    │   └── MahasiswaDAB.java     (query ke database)
    └── view/
        └── FromMahasiswa.java    (tampilan)
```

## Prasyarat

- JDK 27 (sesuai `maven.compiler.release` di `pom.xml`)
- Apache NetBeans
- Laragon atau XAMPP (MySQL di port 3306)
- MySQL Connector/J 9.4.0 (diunduh otomatis oleh Maven)
- Internet saat build pertama

## Langkah Instalasi

1. Clone atau unduh repository ini dari GitHub.
2. Buka NetBeans, pilih **File → Open Project**, lalu pilih folder `mavenproject1`.
3. Pastikan `pom.xml` memuat dependency berikut:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.4.0</version>
</dependency>
```

4. Nyalakan MySQL lewat Laragon atau XAMPP.
5. Import database (lihat bagian berikut).
6. Klik kanan project → **Clean and Build**.
7. Klik kanan `App.java` → **Run File**.

Pengaturan koneksi ada di `config/koneksi.java`: user `root`, password kosong, port `3306`. Sesuaikan jika pengaturan MySQL berbeda.

## Import Database

**Cara 1: phpMyAdmin**

1. Buka `http://localhost/phpmyadmin`.
2. Buat database `db_kampus`, lalu klik database tersebut.
3. Pilih tab **Import**, pilih file `db_kampus.sql`, lalu klik **Go** / **Import**.

**Cara 2: HeidiSQL**

1. Buka koneksi ke MySQL.
2. Pilih **File → Run SQL file**, lalu pilih `db_kampus.sql`.
3. Tekan **F5** untuk refresh.

**Cara manual** (jika file `.sql` tidak ada):

```sql
CREATE DATABASE IF NOT EXISTS db_kampus;
USE db_kampus;

CREATE TABLE IF NOT EXISTS mahasiswa (
    nim     VARCHAR(20)  PRIMARY KEY,
    nama    VARCHAR(100) NOT NULL,
    jurusan VARCHAR(50),
    alamat  VARCHAR(200)
);
```

## Pembagian Peran Anggota

| No | Nama | Peran | Tugas |
|----|------|-------|-------|
| 1 | Ayyis | Ketua dan integrasi | Mengatur tugas, `App.java`, menggabungkan semua bagian |
| 2 | Indah | Database | Membuat `db_kampus`, tabel `mahasiswa`, ekspor `.sql` |
| 3 | Fajri | Koneksi | `koneksi.java`, dependency di `pom.xml` |
| 4 | Hanif | Model | `Mahasiswa.java`, `MahasiswaDAB.java` |
| 5 | Tiwi | View | Tampilan `FromMahasiswa.java` |
| 6 | Faizal | Controller | `Controller.java`, fungsi tombol dan tabel |
| 7 | Damar | Pengujian dan dokumentasi | Menguji fitur, `basisdata.md`, unggah ke GitHub |
