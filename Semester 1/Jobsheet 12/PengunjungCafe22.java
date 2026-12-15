public class PengunjungCafe22 { 
 
    // varargs: String... berarti boleh menerima 0, 1, atau banyak argumen String
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:"); // judul daftar
        for (int i = 0; i < namaPengunjung.length; i++) { // varargs diperlakukan sebagai array, jadi punya length
            System.out.println("- " + namaPengunjung[i]); // mencetak nama ke-i
        } // akhir for
    } // akhir fungsi daftarPengunjung
 
    // versi for-each (pertanyaan 2a)
    static void daftarPengunjungForEach(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung (for-each):"); // judul daftar
        for (String nama : namaPengunjung) { // mengambil setiap elemen array satu per satu
            System.out.println("- " + nama); // mencetak nama
        } // akhir for-each
    } // akhir fungsi
 
    // pertanyaan 3: parameter biasa harus di depan, varargs harus paling akhir
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja); // mencetak nomor meja
        for (String nama : namaPengunjung) { // perulangan semua nama
            System.out.println("- " + nama); // mencetak nama
        } // akhir for-each
    } // akhir fungsi
 
    // pertanyaan 4: varargs int untuk menjumlah harga, mengembalikan total
    static int hitungTotalBelanja(int... harga) {
        int total = 0; // penampung jumlah, awalnya 0
        for (int h : harga) { // melewati setiap harga yang dikirim
            total += h; // menambahkan ke total
        } // akhir for-each
        return total; // mengembalikan jumlah seluruh harga
    } // akhir fungsi
 
    public static void main(String[] args) { // fungsi utama
        daftarPengunjung("Ali", "Budi", "Citra"); // 3 argumen
        daftarPengunjung("Andi"); // 1 argumen
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih"); // 4 argumen
        daftarPengunjung(); // 0 argumen: tetap berjalan, hanya judul yang tampil (array kosong)
 
        String[] tamu = {"Ali", "Budi", "Citra"}; // array biasa
        daftarPengunjung(tamu); // array boleh langsung dikirim ke parameter varargs
        daftarPengunjungForEach("Hana", "Indra"); // contoh pemakaian for-each
        daftarPengunjung(5, "Joko", "Kiki"); // nomor meja + daftar nama
 
        System.out.println("Total 1 argumen: " + hitungTotalBelanja(15000)); // uji 1 argumen
        System.out.println("Total 3 argumen: " + hitungTotalBelanja(15000, 20000, 22000)); // uji 3 argumen
        System.out.println("Total 5 argumen: " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000)); // uji 5 argumen
    } // akhir fungsi main
} // akhir class    
