import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class KurirLogistikBLJR { // Deklarasi kelas utama program

    // Function 1: Menghitung rata-rata paket dari hari yang berhasil saja (mengabaikan nilai 0)
    public static double hitungRataRataTerkirim(double[] dataPaket, int hariGagal) {
        double totalPaket = 0; // Variabel penyimpan total seluruh paket terkirim
        int hariBerhasil = dataPaket.length - hariGagal; // Menghitung jumlah hari yang tidak bernilai 0

        for (double jumlah : dataPaket) { // Perulangan for-each untuk menjumlahkan isi array
            totalPaket += jumlah; // Nilai 0 tidak menambah total, sehingga aman ikut dijumlahkan
        }

        if (hariBerhasil == 0) { // Mencegah pembagian dengan 0 jika semua hari gagal (pembagian 0 = error/NaN)
            return 0; // Jika semua hari gagal, rata-rata dianggap 0
        }
        return totalPaket / hariBerhasil; // Mengembalikan rata-rata khusus hari yang berhasil
    }

    // Function 2: Menentukan predikat kinerja kurir berdasarkan nilai rata-rata
    public static String tentukanPredikat(double rataRata) {
        if (rataRata >= 30) { // Kondisi batas kelayakan minimal 30 paket per hari
            return "SANGAT BAIK"; // Mengembalikan status jika syarat terpenuhi
        } else {
            return "PERLU EVALUASI"; // Mengembalikan status jika rata-rata di bawah 30
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Membuat objek Scanner untuk input pengguna
        double[] dataPaket = new double[5]; // Array 1 dimensi berukuran 5 untuk menyimpan data 5 hari
        int hariGagal = 0; // Penghitung banyaknya hari dengan pengiriman 0 (gagal)

        // Input data pengiriman selama 5 hari sekaligus menghitung jumlah hari gagal
        for (int i = 0; i < dataPaket.length; i++) {
            System.out.print("Paket terkirim hari ke-" + (i + 1) + ": ");
            dataPaket[i] = sc.nextDouble(); // Menyimpan input ke elemen array indeks ke-i

            if (dataPaket[i] == 0) { // Mengecek apakah pada hari ke-i terjadi kegagalan pengiriman
                hariGagal++; // Menambah jumlah hari gagal
            }
        }

        // Memanggil kedua function dari main dan menyimpan nilai kembaliannya
        double rataRata = hitungRataRataTerkirim(dataPaket, hariGagal);
        String predikat = tentukanPredikat(rataRata);

        // Menampilkan rekap hasil evaluasi kurir
        System.out.println("\n=== HASIL EVALUASI KURIR ===");
        System.out.println("Jumlah hari gagal       : " + hariGagal + " hari");
        System.out.printf("Rata-rata hari berhasil : %.1f paket\n", rataRata);
        System.out.println("Predikat kinerja        : " + predikat);

        sc.close(); // Menutup objek Scanner
    }
}
