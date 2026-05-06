import java.util.ArrayList;

public class Transaksi {
    private ArrayList<TransaksiItem> daftarItem = new ArrayList<>();
    private double total;
    private double diskon;
    private double pajak;

    public void tambahItem(TransaksiItem item) {
        daftarItem.add(item);
    }

    public void tampilkanTransaksi() {
        System.out.println("=== Daftar Transaksi ===");
        for (TransaksiItem item : daftarItem) {
            System.out.println(item.getNamaBarang() + 
                " x" + item.getJumlah() + 
                " = Rp" + item.getSubtotal());
        }
    }

    public double hitungTotal() {
        total = 0;
        for (TransaksiItem item : daftarItem) {
            total += item.getSubtotal();
        }

        hitungDiskon();
        hitungPajak();

        return total - diskon + pajak;
    }

    private void hitungDiskon() {
        if (total > 100000) {
            diskon = total * 0.1; // diskon 10%
        } else {
            diskon = 0;
        }
    }

    private void hitungPajak() {
        pajak = total * 0.1; // pajak 10%
    }

    public void cetakStruk() {
        System.out.println("\n===== STRUK =====");
        tampilkanTransaksi();
        System.out.println("------------------");
        System.out.println("Total     : Rp" + total);
        System.out.println("Diskon    : Rp" + diskon);
        System.out.println("Pajak     : Rp" + pajak);
        System.out.println("Bayar     : Rp" + (total - diskon + pajak));
        System.out.println("==================");
    }
}