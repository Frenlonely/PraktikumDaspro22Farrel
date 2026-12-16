public class Percobaan1 { // Deklarasi class Percobaan1 

    // Fungsi rekursif untuk menghitung nilai faktorial dari bilangan n
    static int faktorialRekursif(int n) {
        if (n == 0) { // Base Case: kondisi berhenti saat n mencapai 0 (0! = 1)
            return (1); // Mengembalikan nilai dasar 1 ke pemanggil sebelumnya
        } else {
            // Recursion Call: memanggil fungsi ini sendiri dengan nilai (n - 1) agar mendekati Base Case
            return (n * faktorialRekursif(n - 1));
        }
    }

    // Fungsi iteratif menggunakan perulangan for sebagai pembanding fungsi rekursif
    static int faktorialIteratif(int n) {
        int faktor = 1; // Variabel akumulator untuk menyimpan hasil perkalian berulang
        for (int i = n; i >= 1; i--) { // Perulangan mundur dari nilai n hingga 1
            faktor = faktor * i; // Mengalikan nilai faktor saat ini dengan i
        }
        return faktor; // Mengembalikan hasil akhir faktorial
    }

    public static void main(String[] args) {
        // Memanggil fungsi faktorialRekursif dengan argumen 5 dan mencetak hasilnya (120)
        System.out.println(faktorialRekursif(5));
        // Memanggil fungsi faktorialIteratif dengan argumen 5 dan mencetak hasilnya (120)
        System.out.println(faktorialIteratif(5));
    }
}
