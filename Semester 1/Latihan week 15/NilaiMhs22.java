import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class NilaiMhs22 { // Deklarasi kelas utama 

    // Fungsi tambahan untuk memvalidasi agar setiap nilai yang diinput berada di rentang 0-100
    public static double inputNilaiValid(Scanner sc, String keterangan) {
        double nilai;
        while (true) { // Perulangan terus berjalan sampai pengguna memasukkan nilai yang valid
            System.out.print(keterangan);
            nilai = sc.nextDouble(); // Membaca input nilai bertipe double
            if (nilai >= 0 && nilai <= 100) { // Mengecek apakah nilai valid (0 sampai 100)
                return nilai; // Mengembalikan nilai yang valid dan keluar dari fungsi
            }
            System.out.println("Nilai tidak valid (harus 0-100), silakan ulangi!");
        }
    }

    // Fungsi 1 (Wajib): Menghitung dan mengembalikan Nilai Akhir (NA) sesuai bobot persentase
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        // Rumus: 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    // Fungsi 2 (Wajib): Menentukan status kelulusan berdasarkan Nilai Akhir (NA)
    public static String tentukanStatus(double na) {
        if (na > 50) { // Jika NA lebih dari 50 maka dinyatakan LULUS
            return "LULUS";
        } else { // Selain itu (NA <= 50) dinyatakan TIDAK LULUS
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int jumlahMhs = 0; // Penghitung total mahasiswa yang diinput
        int jumlahLulus = 0; // Penghitung jumlah mahasiswa yang lulus
        int jumlahTidakLulus = 0; // Penghitung jumlah mahasiswa yang tidak lulus
        String ulang; // Variabel untuk menyimpan jawaban konfirmasi "y" atau "t"

        do { // Perulangan untuk menginput data mahasiswa satu per satu secara dinamis
            System.out.println("\n=== Input Data Mahasiswa ke-" + (jumlahMhs + 1) + " ===");
            System.out.print("Nama Mahasiswa : ");
            String nama = sc.nextLine(); // Membaca nama mahasiswa (bisa mengandung spasi)

            // Memanggil fungsi validasi untuk input nilai Kuis, UTS, dan UAS (0-100)
            double kuis = inputNilaiValid(sc, "Nilai Kuis     : ");
            double uts = inputNilaiValid(sc, "Nilai UTS      : ");
            double uas = inputNilaiValid(sc, "Nilai UAS      : ");

            // Array 1 dimensi berukuran 5 untuk menyimpan 5 nilai Tugas mahasiswa
            double[] nilaiTugas = new double[5];
            double totalTugas = 0; // Akumulator untuk menjumlahkan kelima nilai tugas

            for (int i = 0; i < nilaiTugas.length; i++) { // Perulangan input 5 nilai tugas
                nilaiTugas[i] = inputNilaiValid(sc, "Nilai Tugas " + (i + 1) + "  : ");
                totalTugas += nilaiTugas[i]; // Menambahkan nilai tugas ke-i ke totalTugas
            }

            double rataTugas = totalTugas / nilaiTugas.length; // Menghitung rata-rata dari 5 nilai tugas

            // Memanggil fungsi hitungNilaiAkhir dan tentukanStatus dari main
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            // Menampilkan hasil perhitungan untuk mahasiswa yang baru saja diinput
            System.out.printf("-> Nilai Akhir %s: %.2f | Status: %s\n", nama, na, status);

            // Memperbarui rekap jumlah keseluruhan, lulus, dan tidak lulus
            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine(); // Membersihkan karakter newline (Enter) tersisa sebelum membaca String ulang
            System.out.print("\nTambah mahasiswa? (y/t): ");
            ulang = sc.nextLine(); // Membaca jawaban apakah ingin menambah mahasiswa lagi

        } while (ulang.equalsIgnoreCase("y")); // Berulang selama pengguna mengetik 'y' atau 'Y'

        // Menampilkan rekap akhir seluruh mahasiswa setelah perulangan selesai
        System.out.println("\n========== REKAP AKHIR KELAS ==========");
        System.out.println("Jumlah Mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah Lulus       : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus : " + jumlahTidakLulus);

        sc.close(); // Menutup Scanner
    }
}
