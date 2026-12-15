import java.util.Scanner; // Mengimpor kelas Scanner

public class RekapLaundrymodif22 { // Deklarasi kelas 

    // Fungsi untuk menginputkan data berat cucian dengan label "Hari ke-1", "Hari ke-2", dst.
    public static void inputData(int[][] data, String[] layanan, int jmlHari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) { // Perulangan baris sesuai jumlah layanan inputan
            System.out.println("\nInput berat cucian (kg) untuk layanan: " + layanan[i]);
            for (int j = 0; j < jmlHari; j++) { // Perulangan kolom sesuai jumlah hari inputan
                System.out.print("  Hari ke-" + (j + 1) + ": "); // Menampilkan label Hari ke-1, ke-2, dst.
                data[i][j] = sc.nextInt(); // Menyimpan berat cucian ke array 2D
            }
        }
    }

    // Fungsi untuk menampilkan tabel dengan ukuran kolom dinamis sesuai jumlah hari
    public static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("\n==================== REKAP BERAT CUCIAN (KG) ====================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < jmlHari; j++) { // Mencetak header kolom Hari ke-1 sampai Hari ke-N
            System.out.printf("%-10s", "Hari ke-" + (j + 1));
        }
        System.out.println("\n-----------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) { // Mencetak setiap baris layanan
            System.out.printf("%-15s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < jmlHari; j++) { // Mencetak berat tiap hari
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=================================================================");
    }

    // Fungsi untuk menghitung total berat satu layanan selama seluruh hari yang diinputkan
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) { // Panjang kolom otomatis menyesuaikan jumlah hari
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Fungsi untuk menampilkan layanan dengan total berat cucian tertinggi
    public static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    // Fungsi untuk mencari indeks hari dengan total berat cucian terbesar
    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) { // Iterasi kolom (hari)
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) { // Iterasi baris (layanan)
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    // Fungsi untuk menghitung dan menampilkan pendapatan tiap layanan serta total keseluruhan
    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        int totalPendapatanSemua = 0;
        System.out.println("\n--- Rincian Pendapatan Per Layanan ---");

        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatanLayanan;
            System.out.printf("%-15s (%d kg x Rp%,d) = Rp%,d\n",
                    layanan[i], beratLayanan, harga[i], pendapatanLayanan);
        }
        System.out.printf("Total Pendapatan Keseluruhan (%d Hari): Rp%,d\n", jmlHari, totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat satu objek Scanner utama

        // Membaca jumlah layanan dan jumlah hari dari pengguna
        System.out.print("Masukkan jumlah jenis layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari rekap: ");
        int jmlHari = sc.nextInt();
        sc.nextLine(); // Membersihkan karakter newline (Enter) tersisa di buffer sebelum membaca String

        // Membuat array 1D dan 2D dengan ukuran dinamis sesuai input pengguna
        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        // Membaca nama layanan dan harga per kg untuk masing-masing layanan
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("\nMasukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine(); // Membaca nama layanan (bisa mengandung spasi)
            System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
            harga[i] = sc.nextInt(); // Membaca harga layanan
            sc.nextLine(); // Membersihkan buffer newline untuk iterasi berikutnya
        }

        // Memanggil seluruh fungsi pengolahan data
        inputData(data, layanan, jmlHari, sc);
        tampilTabel(data, layanan, harga, jmlHari);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1)); // Menampilkan dalam format Hari ke-N

        hitungPendapatan(data, layanan, harga, jmlHari);
        sc.close(); // Menutup Scanner
    }
}
