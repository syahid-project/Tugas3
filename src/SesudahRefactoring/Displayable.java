package SesudahRefactoring;

public interface Displayable {

    /**
     * Menampilkan struk pembelian ke layar.
     *
     * @param barang      objek barang yang dibeli
     * @param totalBayar  total yang harus dibayar setelah diskon
     */
    void tampilkanStruk(Barang barang, double totalBayar);
}

