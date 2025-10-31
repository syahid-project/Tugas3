package SebelumRefactoring;

import java.util.Scanner;

public class KasirApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM KASIR MINI ===");
        System.out.print("Masukkan nama barang: ");
        String namaBarang = input.nextLine();

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        double total = harga * jumlah;
        double diskon = 0.1; // 10%
        if (total > 100000) {
            total = total - (total * diskon);
        }

        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Nama Barang : " + namaBarang);
        System.out.println("Harga Satuan: " + harga);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total Bayar : " + total);

        input.close();
    }
}
