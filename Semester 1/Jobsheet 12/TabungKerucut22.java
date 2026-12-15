import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class TabungKerucut22 { // Deklarasi kelas utama 

    // Fungsi untuk menghitung dan mengembalikan luas lingkaran (bertipe double)
    public static double luasLingkaran(double r) {
        return Math.PI * r * r; // Menghitung luas lingkaran (pi * r^2) dan mengembalikannya
    }

    // Fungsi untuk menghitung volume tabung dengan memanggil fungsi luasLingkaran
    public static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t; // Memanggil luasLingkaran(r) sebagai luas alas lalu dikali tinggi
    }

    // Fungsi untuk menghitung luas permukaan tabung
    public static double luasPermukaanTabung(double r, double t) {
        return (2 * luasLingkaran(r)) + (2 * Math.PI * r * t); // 2 * luas alas + luas selimut tabung
    }

    // Fungsi untuk menghitung volume kerucut dengan memanggil fungsi volumeTabung lalu dibagi 3
    public static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0; // Menggunakan 3.0 agar pembagian menghasilkan bilangan desimal akurat
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner untuk input pengguna
        int pilihan; // Variabel untuk menyimpan pilihan menu

        do { // Perulangan menu agar program berjalan terus sampai pengguna memilih 0
            System.out.println("\n=== MENU BANGUN RUANG (TABUNG & KERUCUT) ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = sc.nextInt(); // Membaca pilihan menu dari pengguna

            if (pilihan >= 1 && pilihan <= 4) { // Validasi jika pilihan berada di antara 1 sampai 4
                System.out.print("Masukkan jari-jari (r): ");
                double r = sc.nextDouble(); // Membaca input jari-jari

                if (pilihan == 1) {
                    // Memanggil fungsi luasLingkaran dan menampilkan hasilnya
                    System.out.printf("Luas Lingkaran = %.2f\n", luasLingkaran(r));
                } else {
                    System.out.print("Masukkan tinggi (t): ");
                    double t = sc.nextDouble(); // Membaca input tinggi untuk tabung/kerucut

                    if (pilihan == 2) {
                        System.out.printf("Volume Tabung = %.2f\n", volumeTabung(r, t));
                    } else if (pilihan == 3) {
                        System.out.printf("Luas Permukaan Tabung = %.2f\n", luasPermukaanTabung(r, t));
                    } else if (pilihan == 4) {
                        System.out.printf("Volume Kerucut = %.2f\n", volumeKerucut(r, t));
                    }
                }
            } else if (pilihan != 0) { // Jika input bukan 0 dan di luar 1-4
                System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0); // Berhenti jika pengguna memasukkan angka 0

        System.out.println("Program selesai.");
        sc.close(); // Menutup Scanner
    }
}
