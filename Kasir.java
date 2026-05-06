import java.util.ArrayList;
import java.util.Scanner;

public class Kasir {
    private ArrayList<Barang> daftarBarang = new ArrayList<>();
    private Transaksi transaksi = new Transaksi();
    private Scanner input = new Scanner(System.in);

    public void tambahBarang() {
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Nama: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        double harga = input.nextDouble();

        System.out.print("Stok: ");
        int stok = input.nextInt();

        daftarBarang.add(new Barang(id, nama, harga, stok));
        System.out.println("Barang berhasil ditambahkan!");
    }

    public void tampilkanBarang() {
        System.out.println("\n=== Daftar Barang ===");
        for (Barang b : daftarBarang) {
            b.tampilkan();
        }
    }

    public void beliBarang() {
        tampilkanBarang();

        System.out.print("Masukkan ID barang: ");
        int id = input.nextInt();

        System.out.print("Jumlah beli: ");
        int jumlah = input.nextInt();

        for (Barang b : daftarBarang) {
            if (b.getId() == id && b.getStok() >= jumlah) {
                b.updateStok(jumlah);
                transaksi.tambahItem(new TransaksiItem(b, jumlah));
                System.out.println("Berhasil ditambahkan ke transaksi!");
                return;
            }
        }

        System.out.println("Barang tidak ditemukan / stok tidak cukup!");
    }

    public void tampilkanTransaksi() {
        transaksi.tampilkanTransaksi();
    }

    public void hitungTotal() {
        double total = transaksi.hitungTotal();
        System.out.println("Total bayar: Rp" + total);
    }

    public void bayar() {
        transaksi.hitungTotal();
        transaksi.cetakStruk();
        transaksi = new Transaksi(); // reset transaksi
    }
}