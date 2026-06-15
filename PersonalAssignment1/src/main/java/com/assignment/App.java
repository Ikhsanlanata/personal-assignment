package com.assignment;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Inisialisasi array untuk menyimpan 5 objek Mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];

        // Membuat 5 objek mahasiswa dengan data berbeda
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        // ===== Memanggil fungsi untuk masing-masing soal =====
        soal1(daftar);

        // Scanner scanner = new Scanner(System.in);
        // soal2(daftar, scanner);
        // scanner.close();

        // soal3(daftar);
    }

    // ===== Soal 1: Menampilkan seluruh data mahasiswa =====
    static void soal1(Mahasiswa[] daftar) {
        // Menampilkan header dan seluruh data mahasiswa
        System.out.println("=== Data Mahasiswa ===");

        // Menggunakan loop untuk menampilkan seluruh data mahasiswa
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo(); // memanggil method tampilkanInfo() dari class Mahasiswa

            // Tambahkan baris kosong di antara data (kecuali setelah mahasiswa terakhir)
            if (i < daftar.length - 1) {
                System.out.println();
            }
        }
    }

    // ===== Soal 2: Update IPK via Scanner =====
    static void soal2(Mahasiswa[] daftar, Scanner scanner) {
        System.out.println();

        // Meminta input NIM mahasiswa yang akan diupdate
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimTarget = scanner.nextLine();

        // Meminta input IPK baru
        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = scanner.nextDouble();

        // Mencari mahasiswa berdasarkan NIM dan melakukan update
        boolean ditemukan = false;
        Mahasiswa mahasiswaUpdate = null;

        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i].getNim().equals(nimTarget)) {
                daftar[i].updateIpk(ipkBaru); // memanggil method updateIpk()
                mahasiswaUpdate = daftar[i];
                ditemukan = true;
                break;
            }
        }

        // Menampilkan hasil update
        if (ditemukan) {
            System.out.println("Data berhasil diperbarui!");
            System.out.println();
            System.out.println("=== Data Mahasiswa ===");
            mahasiswaUpdate.tampilkanInfo(); // menampilkan info mahasiswa yang diupdate
            mahasiswaUpdate.cekKelulusan(); // menampilkan status kelulusan
        } else {
            System.out.println("Mahasiswa dengan NIM " + nimTarget + " tidak ditemukan.");
        }
    }

    // ===== Soal 3: Tampilkan seluruh data mahasiswa beserta predikat =====
    static void soal3(Mahasiswa[] daftar) {
        System.out.println();
        System.out.println("=== Data Mahasiswa ===");

        // Loop untuk menampilkan data mahasiswa beserta status kelulusan dan predikat
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo(); // menampilkan info dasar mahasiswa
            daftar[i].cekKelulusan(); // menampilkan status kelulusan
            daftar[i].hitungPredikat(); // menampilkan predikat akademik

            // Baris kosong antar mahasiswa (kecuali setelah yang terakhir)
            if (i < daftar.length - 1) {
                System.out.println();
            }
        }
    }
}
