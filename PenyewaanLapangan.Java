
import java.util.Scanner;

public class PenyewaanLapangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, lapangan, tanggal;
        int pilihan, jam, durasi, harga;
        double total;

        System.out.println("=== SISTEM PENYEWAAN LAPANGAN ===");

        System.out.print("Masukkan nama penyewa: ");
        nama = input.nextLine();

        System.out.println("\nPilih jenis lapangan:");
        System.out.println("1. Futsal - Rp100000/jam");
        System.out.println("2. Badminton - Rp50000/jam");
        System.out.println("3. Basket - Rp80000/jam");

        System.out.print("Masukkan pilihan: ");
        pilihan = input.nextInt();

        if (pilihan == 1) {
            lapangan = "Futsal";
            harga = 100000;
        } else if (pilihan == 2) {
            lapangan = "Badminton";
            harga = 50000;
        } else if (pilihan == 3) {
            lapangan = "Basket";
            harga = 80000;
        } else {
            System.out.println("Lapangan tidak tersedia.");
            input.close();
            return;
        }

        input.nextLine();

        System.out.print("Masukkan tanggal penyewaan: ");
        tanggal = input.nextLine();

        System.out.print("Masukkan jam penyewaan (0-23): ");
        jam = input.nextInt();

        if (jam < 0 || jam > 23) {
            System.out.println("Jam tidak valid.");
            input.close();
            return;
        }

        // Pengecekan ketersediaan jam
        // Contoh: jam 10 sudah digunakan
        while (jam == 10) {
            System.out.println("Jam tersebut sudah disewa.");
            System.out.print("Masukkan jam lain: ");
            jam = input.nextInt();

            if (jam < 0 || jam > 23) {
                System.out.println("Jam tidak valid.");
                input.close();
                return;
            }
        }

        System.out.print("Masukkan durasi penyewaan: ");
        durasi = input.nextInt();

        if (durasi <= 0 || jam + durasi > 24) {
            System.out.println("Durasi tidak valid.");
            input.close();
            return;
        }

        total = harga * durasi;

        System.out.println("\n=== DETAIL PENYEWAAN ===");
        System.out.println("Nama penyewa: " + nama);
        System.out.println("Jenis lapangan: " + lapangan);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Jam mulai: " + jam + ":00");
        System.out.println("Durasi: " + durasi + " jam");
        System.out.println("Total biaya: Rp" + total);

        System.out.println("Penyewaan berhasil dicatat.");

        input.close();
    }
}
