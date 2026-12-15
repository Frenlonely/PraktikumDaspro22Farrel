import java.util.Scanner; // mengimpor Scanner untuk input
 
public class HitungBalokpart222 { 
    public static void main(String[] args) { // fungsi utama, semua proses ditulis di sini
        Scanner input = new Scanner(System.in); // membuat Scanner
        int p, l, t, L, vol; // deklarasi variabel
 
        System.out.println("Masukkan panjang"); // meminta panjang
        p = input.nextInt(); // membaca panjang
 
        System.out.println("Masukkan lebar"); // meminta lebar
        l = input.nextInt(); // membaca lebar
 
        System.out.println("Masukkan tinggi"); // meminta tinggi
        t = input.nextInt(); // membaca tinggi
 
        L = p * l; // menghitung luas langsung
        System.out.println("Luas persegi panjang adalah " + L); // menampilkan luas
        vol = p * l * t; // menghitung volume langsung
        System.out.println("Volume balok adalah " + vol); // menampilkan volume
 
        input.close(); // menutup Scanner
    } // akhir fungsi main
} // akhir class