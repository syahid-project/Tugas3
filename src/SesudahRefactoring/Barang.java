package SesudahRefactoring;

public class Barang {
    /** Nama barang. */
    private String nama;
    /** Harga satuan barang. */
    private double harga;
    /** Jumlah barang yang dibeli. */
    private int jumlah;

    /**
     * Membuat objek barang baru dengan nama, harga, dan jumlah.
     *
     * @param nama   nama barang
     * @param harga  harga satuan barang
     * @param jumlah jumlah barang yang dibeli
     */
    public Barang(String nama, double harga, int jumlah) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    /** @return nama barang */
    public String getNama() { return nama; }

    /** @return harga satuan barang */
    public double getHarga() { return harga; }

    /** @return jumlah barang yang dibeli */
    public int getJumlah() { return jumlah; }
}
