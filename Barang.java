public class Barang {
    private int id;
    private String nama;
    private double harga;
    private int stok;

    public Barang(int id, String nama, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void updateStok(int jumlah) {
        this.stok -= jumlah;
    }

    public void tampilkan() {
        System.out.println(id + " | " + nama + " | Rp" + harga + " | Stok: " + stok);
    }
}