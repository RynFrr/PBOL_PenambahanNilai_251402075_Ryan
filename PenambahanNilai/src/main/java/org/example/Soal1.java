// Soal1 berisi program kasir Warung Kopi Bu Sari
package org.example;

// Scanner dibutuhkan untuk membaca jumlah gelas yang diketik pembeli
import java.util.Scanner;

// Class Soal1 membungkus program kasir sederhana Warung Kopi Bu Sari
public class Soal1 {
    // Method main adalah pintu masuk program kasir
    public static void main(String[] args) {
        // Harga satu gelas kopi disimpan di konstanta agar tidak ditulis berulang
        final int HARGA_KOPI = 5000;
        // Harga satu gelas teh disimpan di konstanta agar tidak ditulis berulang
        final int HARGA_TEH = 3000;
        // Batas total harga yang membuat pembeli berhak mendapat diskon
        final int BATAS_DISKON = 50000;
        // Besar potongan dalam persen bila total harga mencapai batas diskon
        final int PERSEN_DISKON = 10;

        // Membuat objek Scanner untuk mengambil input dari keyboard
        Scanner input = new Scanner(System.in);

        // Menanyakan jumlah kopi yang dibeli pembeli
        System.out.print("Jumlah kopi  : ");
        // Menyimpan jumlah kopi yang diketik ke dalam variabel bertipe int
        int jumlahKopi = input.nextInt();

        // Menanyakan jumlah teh yang dibeli pembeli
        System.out.print("Jumlah teh   : ");
        // Menyimpan jumlah teh yang diketik ke dalam variabel bertipe int
        int jumlahTeh = input.nextInt();

        // Total harga dihitung dari harga satuan dikali jumlah gelas masing-masing minuman
        int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);

        // Disiapkan bernilai 0 supaya pembeli yang tidak memenuhi syarat tetap punya nilai diskon
        int diskon = 0;
        // Diskon hanya diberikan bila total harga sudah mencapai batas minimal
        if (totalHarga >= BATAS_DISKON) {
            // Potongan dihitung 10% dari total harga
            diskon = totalHarga * PERSEN_DISKON / 100;
        }

        // Uang yang harus dibayar adalah total harga setelah dikurangi potongan
        int totalBayar = totalHarga - diskon;

        // Menampilkan total harga sebelum diskon
        System.out.println("Total harga  : Rp" + totalHarga);
        // Menampilkan besar diskon yang didapat pembeli
        System.out.println("Diskon       : Rp" + diskon);
        // Menampilkan jumlah uang yang akhirnya harus dibayar
        System.out.println("Total bayar  : Rp" + totalBayar);

        // Menutup Scanner
        input.close();
    }
}
