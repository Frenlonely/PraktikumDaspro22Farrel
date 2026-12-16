import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class Percobaan3 { // Deklarasi class Percobaan3 
    // Fungsi rekursif untuk menghitung total saldo setelah ditambah laba 11% per tahun
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) { // Base Case: kondisi berhenti saat lama investasi tersisa 0 tahun
            return (saldo); // Mengembalikan nilai saldo tanpa penambahan laba
        } else {
            // Recursion Call: mengalikan saldo tahun sebelumnya dengan 1.11 (100% saldo + 11% laba)
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Deklarasi objek Scanner dengan nama sc
        double saldoAwal; // Variabel bertipe double untuk menyimpan modal/saldo awal
        int tahun; // Variabel bertipe int untuk menyimpan durasi investasi (dalam tahun)

        // Menerima input dari keyboard
        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble(); // Membaca input saldo awal bertipe double
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt(); // Membaca input lama tahun investasi

        // Memanggil fungsi hitungLaba() dengan mengirimkan 2 argumen (saldoAwal dan tahun)
        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.print(hitungLaba(saldoAwal, tahun));

        sc.close(); // Menutup Scanner setelah selesai digunakan
    }
}
