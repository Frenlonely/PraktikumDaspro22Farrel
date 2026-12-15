import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input

public class KubusLimas22 { // Deklarasi kelas utama

    // Fungsi untuk menghitung luas persegi (mengembalikan int)
    public static int luasPersegi(int s) {
        return s * s; // Menghitung sisi * sisi dan mengembalikan nilainya
    }

    // Fungsi untuk menghitung volume kubus
    public static int volumeKubus(int s) {
        return luasPersegi(s) * s; // Memanggil luasPersegi(s) lalu dikali sisi lagi (s^3)
    }

    // Fungsi untuk menghitung luas permukaan kubus dengan memanggil luasPersegi
    public static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s); // Kubus memiliki 6 sisi persegi yang sama luas
    }

    // Fungsi untuk menghitung volume limas persegi (mengembalikan double agar tidak terpotong)
    public static double volumeLimasPersegi(int s, int t) {
        return (luasPersegi(s) * t) / 3.0; // Membagi dengan 3.0 (double) mencegah pembulatan integer
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner
        int pilihan; // Variabel penyimpan pilihan menu

        do { // Mengulang menu hingga pengguna memilih 0
            System.out.println("\n=== MENU BANGUN RUANG (KUBUS & LIMAS) ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = sc.nextInt(); // Membaca pilihan menu

            if (pilihan >= 1 && pilihan <= 4) { // Memastikan pilihan valid sebelum meminta input sisi
                System.out.print("Masukkan panjang sisi (s): ");
                int s = sc.nextInt(); // Membaca input panjang sisi

                if (pilihan == 1) {
                    System.out.println("Luas Persegi = " + luasPersegi(s));
                } else if (pilihan == 2) {
                    System.out.println("Volume Kubus = " + volumeKubus(s));
                } else if (pilihan == 3) {
                    System.out.println("Luas Permukaan Kubus = " + luasPermukaanKubus(s));
                } else if (pilihan == 4) {
                    System.out.print("Masukkan tinggi limas (t): ");
                    int t = sc.nextInt(); // Membaca input tinggi khusus untuk limas
                    System.out.printf("Volume Limas Persegi = %.2f\n", volumeLimasPersegi(s, t));
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0); // Perulangan berhenti saat pilihan bernilai 0

        System.out.println("Program selesai.");
        sc.close(); // Menutup Scanner
    }
}
