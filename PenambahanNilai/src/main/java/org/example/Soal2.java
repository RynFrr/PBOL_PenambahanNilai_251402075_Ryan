// Soal2 berisi program penghitung nilai kuis Andi
package org.example;

// Class Soal2 membungkus program penghitung nilai kuis Andi
public class Soal2 {
    // Method main adalah pintu masuk program
    public static void main(String[] args) {
        // Kelima nilai kuis disimpan dalam satu array agar bisa diproses dengan perulangan
        int[] nilai = {70, 85, 90, 60, 75};

        // Penampung jumlah seluruh nilai, dimulai dari 0 karena belum ada nilai yang dijumlahkan
        int total = 0;
        // Penampung nilai tertinggi, diisi nilai pertama sebagai pembanding awal
        int tertinggi = nilai[0];
        // Penampung nilai terendah, diisi nilai pertama sebagai pembanding awal
        int terendah = nilai[0];

        // Perulangan for mengunjungi setiap nilai dari indeks 0 sampai indeks terakhir array
        for (int i = 0; i < nilai.length; i++) {
            // Menambahkan nilai ke-i ke dalam total supaya semua nilai ikut terjumlah
            total = total + nilai[i];
            // Nilai tertinggi diperbarui hanya bila nilai ke-i lebih besar dari catatan saat ini
            if (nilai[i] > tertinggi) {
                // Nilai ke-i dijadikan tertinggi yang baru
                tertinggi = nilai[i];
            }
            // Nilai terendah diperbarui hanya bila nilai ke-i lebih kecil dari catatan saat ini
            if (nilai[i] < terendah) {
                // Nilai ke-i dijadikan terendah yang baru
                terendah = nilai[i];
            }
        }

        // Rata-rata dihitung dari total dibagi banyaknya nilai; (double) dipakai agar hasilnya tidak dibulatkan
        double rataRata = (double) total / nilai.length;

        // Menampilkan rata-rata kelas Andi
        System.out.println("Rata-rata      : " + rataRata);
        // Menampilkan nilai tertinggi dari kelima kuis
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Menampilkan nilai terendah dari kelima kuis
        System.out.println("Nilai terendah : " + terendah);

        // Status kelulusan ditentukan dari rata-rata yang minimal 70
        if (rataRata >= 70) {
            // Menampilkan Lulus karena rata-rata sudah memenuhi batas
            System.out.println("Status         : Lulus");
        } else {
            // Menampilkan Remedial karena rata-rata masih di bawah batas
            System.out.println("Status         : Remedial");
        }
    }
}
