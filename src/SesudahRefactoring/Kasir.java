package SesudahRefactoring;

public class Kasir implements Displayable {
    /** Persentase diskon (10%) jika total melebihi Rp100.000. */
    private static final double DISCOUNT_RATE = 0.1;

    /**
     * Menghitung total harga dari sebuah barang.
     *
     * @param barang barang yang dibeli
     * @return total harga (harga × jumlah)
     */
    public double hitungTotal(Barang barang) {
        return barang.getHarga() * barang.getJumlah();
    }

    /**
     * Menghitung besarnya diskon berdasarkan total harga.
     *
     * @param total total harga sebelum diskon
     * @return nilai diskon (0 jika tidak memenuhi syarat)
     */
    public double hitungDiskon(double total) {
        if (total > 100000) {
            return total * DISCOUNT_RATE;
        }
        return 0;
    }

    /**
     * Menampilkan struk pembelian ke layar.
     *
     * @param barang     barang yang dibeli
     * @param totalBayar total yang harus dibayar setelah diskon
     */
    @Override
    public void tampilkanStruk(Barang barang, double totalBayar) {
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Nama Barang : " + barang.getNama());
        System.out.println("Harga Satuan: " + barang.getHarga());
        System.out.println("Jumlah      : " + barang.getJumlah());
        System.out.println("Total Bayar : " + totalBayar);

        System.out.println("\nTerima kasih telah berbelanja di Toko Syahid!");
                if (totalBayar > 100000) {
                    System.out.println("Anda pelanggan terbaik hari ini!");
                }
    }
}
