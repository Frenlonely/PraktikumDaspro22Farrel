import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input dari keyboard

public class Percobaan2 { // Deklarasi class Percobaan2 (

    // Fungsi rekursif untuk menghitung nilai x dipangkatkan y
    static int hitungPangkat(int x, int y) {
        if (y == 0) { // Base Case: berhenti ketika nilai pangkat (y) mencapai 0 (x^0 = 1)
            return (1); // Mengembalikan nilai 1
        } else {
            // Recursion Call: mengalikan x dengan hasil pemanggilan hitungPangkat untuk pangkat (y - 1)
            return (x * hitungPangkat(x, y - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Deklarasi objek Scanner dengan nama sc
        int bilangan, pangkat; // Deklarasi variabel untuk menyimpan basis dan eksponen

        // Menerima input bilangan pokok dan pangkat dari pengguna
        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt(); // Membaca bilangan pokok
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt(); // Membaca nilai pangkat

        // Memanggil fungsi hitungPangkat dengan mengirimkan 2 argumen dan mencetak hasilnya
        System.out.println(hitungPangkat(bilangan, pangkat));

        sc.close(); // Menutup Scanner setelah selesai digunakan
    }
}
