public class TransaksiItem {
    private Barang barang;
    private int jumlah;
    private double subtotal;

    public TransaksiItem(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
        this.subtotal = hitungSubtotal();
    }

    public double hitungSubtotal() {
        return barang.getHarga() * jumlah;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public String getNamaBarang() {
        return barang.getNama();
    }

    public int getJumlah() {
        return jumlah;
    }
}