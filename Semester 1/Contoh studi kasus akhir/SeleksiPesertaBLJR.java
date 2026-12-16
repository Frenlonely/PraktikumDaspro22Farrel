
import java.util.Scanner; // Mengimpor kelas Scanner

public class SeleksiPesertaBLJR { // Deklarasi kelas utama program

    // fungsi pembantu: Memastikan setiap nilai yang diinput berada di rentang 0-100
    public static double inputNilaiValid(Scanner sc, String prompt) {
        double nilai;
        while (true) { // Terus meminta input ulang selama nilai belum valid
            System.out.print(prompt);
            nilai = sc.nextDouble(); // Membaca input angka desimal/bulat
            if (nilai >= 0 && nilai <= 100) { // Validasi rentang nilai 0 sampai 100
                return nilai; // Mengembalikan nilai valid dan keluar dari perulangan
            }
            System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
        }
    }

    // fungsi 1: Menghitung dan mengembalikan Skor Akhir sesuai persentase bobot
    public static double hitungSkorAkhir(double logika, double coding, double wawancara, double rataProject) {
        // Bobot: 25% Logika + 35% Coding + 20% Wawancara + 20% rata-rata 5 Mini Project
        return (0.25 * logika) + (0.35 * coding) + (0.20 * wawancara) + (0.20 * rataProject);
    }

    // fungsi 2: Menentukan status kelulusan seleksi berdasarkan Skor Akhir
    public static String tentukanHasilSeleksi(double skorAkhir) {
        if (skorAkhir >= 75) { // Syarat diterima apabila skor akhir minimal 75
            return "DITERIMA";
        } else {
            return "TIDAK DITERIMA";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner
        int totalPeserta = 0; // Penghitung jumlah seluruh peserta yang mendaftar
        int jumlahDiterima = 0; // Penghitung peserta yang lolos seleksi
        int jumlahDitolak = 0; // Penghitung peserta yang tidak lolos seleksi
        String lanjut; // Variabel penampung jawaban konfirmasi "y" atau "t"

        do { // Perulangan berjalan minimal 1 kali dan berulang selama pengguna mengetik 'y'
            System.out.println("\n=== INPUT DATA PESERTA KE-" + (totalPeserta + 1) + " ===");
            System.out.print("Nama Peserta    : ");
            String nama = sc.nextLine(); // Membaca nama lengkap peserta

            // Membaca 3 komponen nilai utama menggunakan function validasi 0-100
            double logika = inputNilaiValid(sc, "Nilai Logika    : ");
            double coding = inputNilaiValid(sc, "Nilai Coding    : ");
            double wawancara = inputNilaiValid(sc, "Nilai Wawancara : ");

            // Array 1 dimensi berukuran 5 untuk menyimpan 5 nilai Mini Project
            double[] nilaiProject = new double[5];
            double totalProject = 0; // Akumulator penjumlahan 5 nilai project

            for (int i = 0; i < nilaiProject.length; i++) { // Perulangan input 5 nilai project
                nilaiProject[i] = inputNilaiValid(sc, "Mini Project " + (i + 1) + "  : ");
                totalProject += nilaiProject[i]; // Menjumlahkan tiap nilai project ke totalProject
            }

            double rataProject = totalProject / nilaiProject.length; // Menghitung rata-rata 5 project

            // Memanggil kedua function utama dari main
            double skorAkhir = hitungSkorAkhir(logika, coding, wawancara, rataProject);
            String hasil = tentukanHasilSeleksi(skorAkhir);

            // Menampilkan hasil penilaian peserta saat ini
            System.out.printf("-> Skor Akhir %s: %.2f | Hasil: %s\n", nama, skorAkhir, hasil);

            // Memperbarui statistik jumlah peserta, diterima, dan tidak diterima
            totalPeserta++;
            if (hasil.equals("DITERIMA")) {
                jumlahDiterima++;
            } else {
                jumlahDitolak++;
            }

            sc.nextLine(); // Membersihkan karakter Enter tersisa sebelum membaca String konfirmasi
            System.out.print("\nTambah peserta? (y/t): ");
            lanjut = sc.nextLine(); // Membaca pilihan pengguna untuk lanjut atau berhenti

        } while (lanjut.equalsIgnoreCase("y")); // Berulang jika input 'y' atau 'Y'

        // Menampilkan ringkasan akhir setelah seluruh peserta selesai diinput
        System.out.println("\n========== REKAP AKHIR SELEKSI BOOTCAMP ==========");
        System.out.println("Total Peserta        : " + totalPeserta);
        System.out.println("Jumlah Diterima      : " + jumlahDiterima);
        System.out.println("Jumlah Tidak Diterima: " + jumlahDitolak);

        sc.close(); // Menutup Scanner
    }
}
