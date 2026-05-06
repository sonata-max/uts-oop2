import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== APLIKASI KASIR ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Beli Barang");
            System.out.println("4. Tampilkan Transaksi");
            System.out.println("5. Hitung Total");
            System.out.println("6. Bayar");
            System.out.println("7. Keluar");
            System.out.print("Pilih: ");

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Fitur Tambah Barang");
                    break;
                case 2:
                    System.out.println("Fitur Tampilkan Barang");
                    break;
                case 3:
                    System.out.println("Fitur Beli Barang");
                    break;
                case 4:
                    System.out.println("Fitur Tampilkan Transaksi");
                    break;
                case 5:
                    System.out.println("Fitur Hitung Total");
                    break;
                case 6:
                    System.out.println("Fitur Bayar");
                    break;
                case 7:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 7);

        input.close();
    }
}