import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class Tugas1Ganjil { // Deklarasi kelas utama untuk nomor absen ganjil

    // Fungsi rekursif untuk mencetak deret dan menghitung total N bilangan ganjil pertama
    public static int jumlahGanjilRekursif(int n) {
        if (n <= 0) { // Pengaman jika input N bernilai 0 atau negatif agar tidak terjadi infinite recursion
            return 0;
        }
        if (n == 1) { // Base Case: berhenti memanggil diri sendiri saat mencapai suku pertama (1)
            System.out.print(1); // Mencetak bilangan ganjil pertama (1) di awal deret
            return 1; // Mengembalikan nilai dasar 1 ke pemanggil sebelumnya
        } else {
            int suku = 2 * n - 1; // Rumus mencari bilangan ganjil ke-n (contoh: n=5 -> 2*5-1 = 9)
            // Recursion Call: memanggil fungsi untuk (n-1) lebih dulu agar deret tercetak urut dari kecil ke besar
            int total = jumlahGanjilRekursif(n - 1) + suku;
            System.out.print("+" + suku); // Mencetak tanda '+' dan suku ke-n saat fase substitusi (kembali)
            return total; // Mengembalikan hasil akumulasi penjumlahan
        }
    }

    // Fungsi iteratif menggunakan perulangan for sebagai pembanding fungsi rekursif
    public static int jumlahGanjilIteratif(int n) {
        int total = 0; // Variabel akumulator untuk menyimpan jumlah seluruh bilangan ganjil
        for (int i = 1; i <= n; i++) { // Perulangan dari suku ke-1 hingga suku ke-n
            int suku = 2 * i - 1; // Menghitung nilai bilangan ganjil pada iterasi ke-i
            total += suku; // Menambahkan nilai suku ke dalam variabel total
            System.out.print(suku); // Mencetak nilai bilangan ganjil ke-i
            if (i < n) { // Mencetak tanda '+' selama belum mencapai suku terakhir
                System.out.print("+");
            }
        }
        System.out.println("=" + total); // Mencetak tanda '=' beserta hasil akhir iteratif
        return total; // Mengembalikan total hasil perhitungan iteratif
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner untuk input pengguna

        System.out.print("Masukkan N: ");
        int n = sc.nextInt(); // Membaca banyaknya bilangan ganjil yang akan dijumlahkan

        // Eksekusi dan cetak hasil menggunakan fungsi rekursif
        System.out.println("Rekursif:");
        int hasilRekursif = jumlahGanjilRekursif(n);
        System.out.println("=" + hasilRekursif);

        // Eksekusi dan cetak hasil menggunakan fungsi iteratif
        System.out.println("Iteratif:");
        int hasilIteratif = jumlahGanjilIteratif(n);

        // Membandingkan hasil perhitungan antara fungsi rekursif dan iteratif
        if (hasilRekursif == hasilIteratif) {
            System.out.println("Perbandingan: Hasil rekursif dan iteratif SAMA (" + hasilRekursif + ").");
        } else {
            System.out.println("Perbandingan: Hasil rekursif dan iteratif BERBEDA.");
        }

        sc.close(); // Menutup Scanner
    }
}
