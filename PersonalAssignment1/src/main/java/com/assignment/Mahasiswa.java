package com.assignment;

public class Mahasiswa {

    // Atribut private (enkapsulasi) - tidak dapat diakses langsung dari luar class
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    /**
     * Constructor untuk menginisialisasi data mahasiswa.
     *
     * @param nama    Nama lengkap mahasiswa
     * @param nim     Nomor Induk Mahasiswa
     * @param jurusan Jurusan mahasiswa
     * @param ipk     Indeks Prestasi Kumulatif mahasiswa
     */
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // ===== Getter Methods =====

    // Mengembalikan nama mahasiswa
    public String getNama() {
        return nama;
    }

    // Mengembalikan NIM mahasiswa
    public String getNim() {
        return nim;
    }

    // Mengembalikan jurusan mahasiswa
    public String getJurusan() {
        return jurusan;
    }

    // Mengembalikan IPK mahasiswa
    public double getIpk() {
        return ipk;
    }

    // ===== Setter Methods =====

    // Mengubah nama mahasiswa
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Mengubah NIM mahasiswa
    public void setNim(String nim) {
        this.nim = nim;
    }

    // Mengubah jurusan mahasiswa
    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    // Mengubah IPK mahasiswa
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Menampilkan seluruh info mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf("IPK: %.2f%n", ipk);
    }

    // Menampilkan status kelulusan berdasarkan IPK
    // IPK >= 3.00 -> Lulus, IPK < 3.00 -> Belum Lulus
    public void cekKelulusan() {
        if (ipk >= 3.00) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Belum Lulus");
        }
    }

    // Memperbarui nilai IPK mahasiswa dengan nilai baru
    public void updateIpk(double ipkBaru) {
        this.ipk = ipkBaru;
    }

    // Menentukan dan menampilkan predikat akademik berdasarkan rentang IPK
    public void hitungPredikat() {
        String predikat;

        if (ipk >= 3.75) {
            predikat = "Dengan Pujian";
        } else if (ipk >= 3.50) {
            predikat = "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            predikat = "Memuaskan";
        } else {
            predikat = "Perlu Perbaikan";
        }

        System.out.println("Predikat: " + predikat);
    }
}
