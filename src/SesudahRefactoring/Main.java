package SesudahRefactoring;

import java.util.Scanner;

public class Main {
    /**
     * Method utama yang dijalankan pertama kali.
     *
     * @param args argumen dari command line (tidak digunakan di sini)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM KASIR MINI ===");
        System.out.print("Masukkan nama barang: ");
        String nama = input.nextLine();

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        Barang barang = new Barang(nama, harga, jumlah);
        Kasir kasir = new Kasir();

        double total = kasir.hitungTotal(barang);
        double diskon = kasir.hitungDiskon(total);
        double totalBayar = total - diskon;

        kasir.tampilkanStruk(barang, totalBayar);
        input.close();
    }
}
