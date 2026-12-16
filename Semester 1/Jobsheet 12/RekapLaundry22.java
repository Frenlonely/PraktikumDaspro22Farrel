import java.util.Scanner; // Mengimpor kelas Scanner

public class RekapLaundry22 { // Deklarasi kelas utama

    // Fungsi untuk menginputkan data berat cucian setiap layanan untuk setiap hari
    public static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner
        for (int i = 0; i < layanan.length; i++) { // Perulangan baris (jenis layanan)
            System.out.println("\nInput berat cucian (kg) untuk layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) { // Perulangan kolom (hari Senin - Sabtu)
                System.out.print("  Hari " + hari[j] + ": ");
                data[i][j] = sc.nextInt(); // Menyimpan input ke baris ke-i dan kolom ke-j
            }
        }
        sc.close(); // Menutup Scanner setelah input selesai
    }

    // Fungsi untuk menampilkan seluruh data dalam bentuk tabel rapi
    public static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n========================= REKAP BERAT CUCIAN (KG) =========================");
        // Mencetak header kolom tabel dengan format lebar tetap (printf)
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) { // Mencetak nama hari Senin s.d. Sabtu sebagai header kolom
            System.out.printf("%-8s", h);
        }
        System.out.println("\n---------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) { // Iterasi setiap baris layanan
            System.out.printf("%-15s Rp%-8d", layanan[i], harga[i]); // Cetak nama layanan dan harga
            for (int j = 0; j < hari.length; j++) { // Iterasi setiap kolom hari
                System.out.printf("%-8d", data[i][j]); // Cetak berat cucian pada sel [i][j]
            }
            System.out.println(); // Pindah baris setelah satu layanan selesai dicetak
        }
        System.out.println("===========================================================================");
    }

    // Fungsi untuk menghitung total berat cucian satu layanan selama 6 hari
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0; // Variabel akumulator berat
        for (int j = 0; j < data[idxLayanan].length; j++) { // Menjumlahkan seluruh kolom pada baris idxLayanan
            total += data[idxLayanan][j];
        }
        return total; // Mengembalikan total berat layanan tersebut
    }

    // Fungsi untuk menampilkan layanan dengan total berat cucian tertinggi
    public static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0; // Menyimpan indeks layanan dengan berat tertinggi sementara
        int maxBerat = totalPerLayanan(data, 0); // Menghitung total berat layanan pertama sebagai pembanding awal

        for (int i = 1; i < layanan.length; i++) { // Mengecek layanan indeks ke-1 hingga terakhir
            int totalSekarang = totalPerLayanan(data, i); // Memanggil fungsi totalPerLayanan
            if (totalSekarang > maxBerat) { // Jika total berat layanan ini lebih besar
                maxBerat = totalSekarang; // Perbarui nilai berat tertinggi
                idxMax = i; // Perbarui indeks layanan tertinggi
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    // Fungsi untuk mencari dan mengembalikan indeks hari dengan total berat cucian terbesar
    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0; // Menyimpan indeks hari tersibuk sementara
        int maxBeratHari = 0; // Menyimpan total berat harian tertinggi

        for (int j = 0; j < data[0].length; j++) { // Perulangan luar berdasarkan kolom (hari)
            int totalHari = 0; // Akumulator berat pada hari ke-j
            for (int i = 0; i < data.length; i++) { // Perulangan dalam menjumlahkan semua layanan di hari ke-j
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) { // Cek apakah hari ke-j lebih sibuk dari rekor sebelumnya
                maxBeratHari = totalHari; // Simpan total berat tertinggi baru
                idxHariMax = j; // Simpan indeks hari tersibuk
            }
        }
        return idxHariMax; // Mengembalikan indeks hari tersibuk (0 = Senin, ..., 5 = Sabtu)
    }

    // Fungsi untuk menghitung dan menampilkan pendapatan tiap layanan serta total pendapatan 6 hari
    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatanSemua = 0; // Akumulator pendapatan keseluruhan usaha laundry
        System.out.println("\n--- Rincian Pendapatan Per Layanan ---");

        for (int i = 0; i < layanan.length; i++) { // Iterasi tiap layanan
            int beratLayanan = totalPerLayanan(data, i); // Ambil total berat layanan ke-i
            int pendapatanLayanan = beratLayanan * harga[i]; // Kalikan total berat dengan harga per kg
            totalPendapatanSemua += pendapatanLayanan; // Tambahkan ke total pendapatan keseluruhan
            System.out.printf("%-15s (%d kg x Rp%,d) = Rp%,d\n",
                    layanan[i], beratLayanan, harga[i], pendapatanLayanan);
        }
        System.out.printf("Total Pendapatan Keseluruhan (6 Hari): Rp%,d\n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        // Inisialisasi array 1D untuk nama layanan, harga per kg, dan nama hari
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        // Deklarasi array 2D [4 layanan][6 hari] untuk menyimpan data berat cucian
        int[][] data = new int[layanan.length][hari.length];

        // Memanggil seluruh fungsi sesuai urutan alur program
        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data); // Mendapatkan indeks hari tersibuk
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        hitungPendapatan(data, layanan, harga);
    }
}
