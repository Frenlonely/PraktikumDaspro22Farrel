import java.util.Scanner; // Mengimpor kelas Scanner

public class RekapSalesBLJR { // Deklarasi kelas utama program

    // Function 1: Menerima array 1D milik satu sales (1 baris), lalu mengembalikan penjualan tertingginya
    public static int cariPenjualanTertinggi(int[] penjualanSales) {
        int max = penjualanSales[0]; // Menganggap penjualan hari pertama (indeks 0) sebagai nilai tertinggi awal
        for (int i = 1; i < penjualanSales.length; i++) { // Membandingkan mulai dari hari kedua (indeks 1)
            if (penjualanSales[i] > max) { // Jika ditemukan penjualan harian yang lebih besar
                max = penjualanSales[i]; // Memperbarui nilai penjualan tertinggi
            }
        }
        return max; // Mengembalikan angka penjualan tertinggi dalam sehari
    }

    // Function 2: Menentukan status bonus berdasarkan total penjualan 5 hari
    public static String tentukanStatusBonus(int totalPenjualan) {
        if (totalPenjualan > 50) { // Syarat mendapat bonus jika total penjualan lebih dari 50 unit
            return "DAPAT BONUS";
        } else {
            return "TIDAK DAPAT BONUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner

        System.out.print("Masukkan jumlah sales: ");
        int jmlSales = sc.nextInt(); // Membaca jumlah sales (menentukan jumlah baris array 2D)
        sc.nextLine(); // Membersihkan sisa karakter Enter (newline) sebelum membaca String

        String[] namaSales = new String[jmlSales]; // Array 1D untuk menyimpan nama tiap sales
        int[][] penjualan = new int[jmlSales][5]; // Array 2D: baris = sales, kolom = 5 hari pameran

        // Proses input nama dan data penjualan 5 hari untuk setiap sales
        for (int i = 0; i < jmlSales; i++) {
            System.out.print("\nNama sales ke-" + (i + 1) + ": ");
            namaSales[i] = sc.nextLine(); // Membaca nama sales pada baris ke-i

            for (int j = 0; j < 5; j++) { // Perulangan kolom untuk hari ke-1 sampai hari ke-5
                while (true) { // Perulangan validasi agar input berada di rentang 0-20
                    System.out.print("  Penjualan hari ke-" + (j + 1) + " (0-20 unit): ");
                    int unit = sc.nextInt();
                    if (unit >= 0 && unit <= 20) { // Mengecek apakah input valid
                        penjualan[i][j] = unit; // Menyimpan ke sel array 2D baris i, kolom j
                        break; // Keluar dari loop validasi dan lanjut ke hari berikutnya
                    }
                    System.out.println("  Jumlah tidak valid, ulangi!"); // Pesan jika di luar 0-20
                }
            }
            sc.nextLine(); // Membersihkan buffer newline untuk input nama sales berikutnya
        }

        // Bagian 1: Menampilkan rekap per sales (menjumlahkan per baris)
        System.out.println("\n========== REKAP PENJUALAN PER SALES ==========");
        for (int i = 0; i < jmlSales; i++) {
            int totalPerSales = 0; // Akumulator total penjualan untuk sales ke-i
            for (int j = 0; j < 5; j++) {
                totalPerSales += penjualan[i][j]; // Menjumlahkan seluruh kolom pada baris ke-i
            }

            // Memanggil kedua function wajib dengan mengirimkan baris array penjualan[i] dan totalPerSales
            int tertinggi = cariPenjualanTertinggi(penjualan[i]);
            String status = tentukanStatusBonus(totalPerSales);

            System.out.println(namaSales[i] + " -> Total: " + totalPerSales
                    + " unit | Tertinggi/hari: " + tertinggi + " unit | Status: " + status);
        }

        // Bagian 2: Menampilkan total penjualan seluruh sales per hari (menjumlahkan per kolom)
        System.out.println("\n========== REKAP PENJUALAN HARIAN (SEMUA SALES) ==========");
        int hariTerlaris = 1; // Menyimpan nomor hari dengan total penjualan tertinggi
        int maxTotalHari = 0; // Menyimpan rekor total penjualan harian tertinggi

        for (int j = 0; j < 5; j++) { // Perulangan luar berdasarkan kolom (Hari 1 sampai Hari 5)
            int totalHari = 0; // Akumulator penjualan pada hari ke-j
            for (int i = 0; i < jmlSales; i++) { // Perulangan dalam menjumlahkan seluruh sales (baris)
                totalHari += penjualan[i][j];
            }
            System.out.println("Total penjualan Hari ke-" + (j + 1) + ": " + totalHari + " unit");

            if (j == 0 || totalHari > maxTotalHari) { // Mengecek apakah hari ke-j adalah rekor tertinggi baru
                maxTotalHari = totalHari; // Memperbarui rekor total penjualan harian
                hariTerlaris = j + 1; // Menyimpan nomor hari (indeks + 1)
            }
        }

        System.out.println("Hari dengan total penjualan tertinggi: Hari ke-" + hariTerlaris
                + " (" + maxTotalHari + " unit)");

        sc.close(); // Menutup Scanner
    }
}
