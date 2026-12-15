import java.util.Scanner; // mengimpor Scanner untuk input
 
public class HitungBalok22 { 
 
    static int hitungLuas(int pjg, int lb) { // fungsi luas persegi panjang
        int Luas = pjg * lb; // luas = panjang x lebar
        return Luas; // mengembalikan luas
    } // akhir fungsi hitungLuas
 
    static int hitungVolume(int tinggi, int a, int b) { // fungsi volume balok, urutan parameter: tinggi, panjang, lebar
        int volume = hitungLuas(a, b) * tinggi; // memanggil hitungLuas lalu dikali tinggi
        return volume; // mengembalikan volume
    } // akhir fungsi hitungVolume
 
    static int hitungLuasPermukaanBalok(int p, int l, int t) { // fungsi luas permukaan (pertanyaan 4)
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t)); // 2(pl + pt + lt) memakai hitungLuas
    } // akhir fungsi
 
    public static void main(String[] args) { // fungsi utama
        Scanner input = new Scanner(System.in); // membuat Scanner
 
        int p, l, t, L, vol; // deklarasi variabel panjang, lebar, tinggi, luas, volume
 
        System.out.println("Masukkan panjang"); // meminta panjang
        p = input.nextInt(); // membaca panjang
 
        System.out.println("Masukkan lebar"); // meminta lebar
        l = input.nextInt(); // membaca lebar
 
        System.out.println("Masukkan tinggi"); // meminta tinggi
        t = input.nextInt(); // membaca tinggi
 
        L = hitungLuas(p, l); // memanggil fungsi luas
        System.out.println("Luas Persegi Panjang adalah " + L); // menampilkan luas
 
        vol = hitungVolume(t, p, l); // memanggil fungsi volume (urutan argumen: t, p, l)
        System.out.println("Volume Balok adalah " + vol); // menampilkan volume
 
        System.out.println("Luas Permukaan Balok adalah " + hitungLuasPermukaanBalok(p, l, t)); // menampilkan luas permukaan
 
        // pertanyaan 4: menghitung 3 balok berbeda cukup dengan memanggil fungsi yang sama
        int[][] ukuran = {{4, 3, 5}, {6, 2, 7}, {10, 5, 3}}; // data 3 balok: panjang, lebar, tinggi
        for (int i = 0; i < ukuran.length; i++) { // perulangan setiap balok
            int bp = ukuran[i][0]; // panjang balok ke-i
            int bl = ukuran[i][1]; // lebar balok ke-i
            int bt = ukuran[i][2]; // tinggi balok ke-i
            System.out.println("Balok " + (i + 1) + ": volume = " + hitungVolume(bt, bp, bl) // memanggil fungsi volume
                    + ", luas permukaan = " + hitungLuasPermukaanBalok(bp, bl, bt)); // memanggil fungsi luas permukaan
        } // akhir for
 
        input.close(); // menutup Scanner
    } // akhir fungsi main
} // akhir class