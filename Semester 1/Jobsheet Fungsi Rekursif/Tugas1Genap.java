import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class Tugas1Genap { // Deklarasi kelas utama untuk nomor absen genap

    // Fungsi rekursif untuk mencetak deret dan menghitung total N bilangan genap pertama
    public static int jumlahGenapRekursif(int n) {
        if (n <= 0) { // Pengaman jika input N <= 0 agar rekursi tidak berjalan tanpa henti
            return 0;
        }
        if (n == 1) { // Base Case: kondisi berhenti ketika mencapai suku pertama bilangan genap (2)
            System.out.print(2); // Mencetak bilangan genap pertama (2) di awal deret
            return 2; // Mengembalikan nilai dasar 2
        } else {
            int suku = 2 * n; // Rumus mencari bilangan genap ke-n (contoh: n=5 -> 2*5 = 10)
            // Recursion Call: menelusuri hingga n=1 terlebih dahulu sebelum mencetak dan menjumlahkan
            int total = jumlahGenapRekursif(n - 1) + suku;
            System.out.print("+" + suku); // Mencetak tanda '+' dan suku ke-n secara berurutan
            return total; // Mengembalikan hasil akumulasi penjumlahan
        }
    }

    // Fungsi iteratif menggunakan perulangan for sebagai pembanding fungsi rekursif
    public static int jumlahGenapIteratif(int n) {
        int total = 0; // Variabel akumulator penyimpan total penjumlahan
        for (int i = 1; i <= n; i++) { // Perulangan dari suku ke-1 sampai suku ke-n
            int suku = 2 * i; // Menghitung bilangan genap pada urutan ke-i
            total += suku; // Menambahkan nilai suku ke variabel total
            System.out.print(suku); // Mencetak bilangan genap ke-i
            if (i < n) { // Mencetak tanda '+' di antara suku-suku deret
                System.out.print("+");
            }
        }
        System.out.println("=" + total); // Mencetak hasil akhir penjumlahan iteratif
        return total; // Mengembalikan nilai total
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner

        System.out.print("Masukkan N: ");
        int n = sc.nextInt(); // Membaca jumlah suku bilangan genap (N)

        // Memanggil fungsi rekursif dan menampilkan hasilnya
        System.out.println("Rekursif:");
        int hasilRekursif = jumlahGenapRekursif(n);
        System.out.println("=" + hasilRekursif);

        // Memanggil fungsi iteratif dan menampilkan hasilnya
        System.out.println("Iteratif:");
        int hasilIteratif = jumlahGenapIteratif(n);

        // Membandingkan hasil kedua metode perhitungan
        if (hasilRekursif == hasilIteratif) {
            System.out.println("Perbandingan: Hasil rekursif dan iteratif SAMA (" + hasilRekursif + ").");
        } else {
            System.out.println("Perbandingan: Hasil rekursif dan iteratif BERBEDA.");
        }

        sc.close(); // Menutup Scanner
    }
}
