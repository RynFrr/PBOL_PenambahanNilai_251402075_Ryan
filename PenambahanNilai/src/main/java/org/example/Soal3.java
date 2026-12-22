// Soal3 berisi program penghitung biaya parkir kampus
package org.example;

// Class Soal3 membungkus program penghitung biaya parkir kampus Pak Joko
public class Soal3 {
    // Method hitungBiaya menerima lama parkir dalam jam lalu mengembalikan biaya parkirnya
    static int hitungBiaya(int jam) {
        // Tarif jam pertama sesuai soal
        final int TARIF_JAM_PERTAMA = 3000;
        // Tarif untuk setiap jam setelah jam pertama
        final int TARIF_JAM_BERIKUTNYA = 2000;
        // Biaya paling besar yang boleh dikenakan dalam sehari
        final int BIAYA_MAKSIMAL = 15000;

        // Biaya selalu dimulai dari tarif jam pertama karena kendaraan minimal parkir satu jam
        int biaya = TARIF_JAM_PERTAMA;
        // Jam berikutnya hanya dihitung bila kendaraan parkir lebih dari satu jam
        if (jam > 1) {
            // Setiap jam setelah jam pertama menambah tarif Rp2.000
            biaya = biaya + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }
        // Biaya dibatasi ke tarif harian bila hasil hitungannya sudah melebihi batas maksimal
        if (biaya > BIAYA_MAKSIMAL) {
            // Biaya dipotong ke batas maksimal agar tidak melebihi tarif sehari
            biaya = BIAYA_MAKSIMAL;
        }
        // Hasil perhitungan dikembalikan kepada bagian yang memanggil method
        return biaya;
    }

    // Method main adalah pintu masuk program
    public static void main(String[] args) {
        // Method hitungBiaya dipanggil untuk motor yang parkir 1 jam
        int biayaMotor1 = hitungBiaya(1);
        // Method hitungBiaya dipanggil untuk motor yang parkir 4 jam
        int biayaMotor2 = hitungBiaya(4);
        // Method hitungBiaya dipanggil untuk motor yang parkir 10 jam
        int biayaMotor3 = hitungBiaya(10);

        // Total pendapatan adalah jumlah biaya dari ketiga motor
        int totalPendapatan = biayaMotor1 + biayaMotor2 + biayaMotor3;

        // Menampilkan biaya parkir motor pertama
        System.out.println("Motor 1 (1 jam)  : Rp" + biayaMotor1);
        // Menampilkan biaya parkir motor kedua
        System.out.println("Motor 2 (4 jam)  : Rp" + biayaMotor2);
        // Menampilkan biaya parkir motor ketiga
        System.out.println("Motor 3 (10 jam) : Rp" + biayaMotor3);
        // Menampilkan total pendapatan dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}
