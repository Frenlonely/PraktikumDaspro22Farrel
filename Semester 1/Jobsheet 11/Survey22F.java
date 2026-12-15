import java.util.Scanner; // mengimpor class Scanner untuk membaca input dari keyboard

public class Survey22F {
    public static void main(String[] args) { // method utama, titik awal program dijalankan
        Scanner sc = new Scanner(System.in); // membuat objek Scanner untuk membaca input pengguna

        final int JUMLAH_RESPONDEN = 10; // konstanta jumlah responden (baris pada array)
        final int JUMLAH_PERTANYAAN = 6; // konstanta jumlah pertanyaan (kolom pada array)

        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN]; //array 2 dimensi 10 baris x 6 kolom untuk menyimpan jawaban

        for (int i = 0; i < survei.length; i++) { //perulangan luar: berjalan untuk setiap responden (baris)
            System.out.println("Input jawaban responden ke-" + (i + 1)); // menampilkan nomor responden (i + 1 agar mulai dari 1)

            for (int j = 0; j < survei[i].length; j++) { //perulangan dalam: berjalan untuk setiap pertanyaan (kolom)
                int jawaban; // variabel penampung jawaban sementara sebelum divalidasi

                do { // perulangan do-while agar input diulang sampai valid
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): "); // meminta pengguna memasukkan jawaban
                    jawaban = sc.nextInt(); // membaca jawaban berupa bilangan bulat

                    if (jawaban < 1 || jawaban > 5) { // mengecek apakah jawaban di luar rentang 1 sampai 5
                        System.out.println("Jawaban harus antara 1 sampai 5!"); // menampilkan pesan kesalahan
                    } // akhir pengecekan rentang
                } while (jawaban < 1 || jawaban > 5); // ulangi selama jawaban tidak valid

                survei[i][j] = jawaban; // menyimpan jawaban valid ke baris i, kolom j
            } 
        } 

        System.out.println("\n========================================"); // mencetak garis pemisah dan baris kosong
        System.out.println("Rata-rata nilai setiap responden:"); // judul bagian rata-rata per responden

        double totalKeseluruhan = 0; // menampung jumlah seluruh jawaban untuk rata-rata keseluruhan

        for (int i = 0; i < survei.length; i++) { // perulangan untuk setiap responden (baris)
            double totalPerResponden = 0; // reset total ke 0 setiap pindah responden baru

            for (int j = 0; j < survei[i].length; j++) { // perulangan untuk setiap pertanyaan milik responden ke-i
                totalPerResponden += survei[i][j]; // menjumlahkan jawaban pada baris i
            } // akhir perulangan dalam

            totalKeseluruhan += totalPerResponden; // menambahkan total responden ini ke total keseluruhan

            System.out.println("Responden " + (i + 1) + ": " + totalPerResponden / survei[i].length); // rata-rata = total dibagi jumlah kolom
        } // akhir perulangan responden

        // ===================== RATA-RATA SETIAP PERTANYAAN =====================
        System.out.println("\n========================================"); // mencetak garis pemisah dan baris kosong
        System.out.println("Rata-rata nilai setiap pertanyaan:"); // judul bagian rata-rata per pertanyaan

        for (int j = 0; j < survei[0].length; j++) { // perulangan luar berdasarkan kolom (pertanyaan)
            double totalPerPertanyaan = 0; // reset total ke 0 setiap pindah pertanyaan baru

            for (int i = 0; i < survei.length; i++) { // perulangan dalam berdasarkan baris (responden)
                totalPerPertanyaan += survei[i][j]; // menjumlahkan jawaban semua responden pada kolom j
            } // akhir perulangan dalam

            System.out.println("Pertanyaan " + (j + 1) + ": " + totalPerPertanyaan / survei.length); // rata-rata = total dibagi jumlah responden
        } // akhir perulangan pertanyaan

        // ===================== RATA-RATA KESELURUHAN =====================
        System.out.println("\n========================================"); // mencetak garis pemisah dan baris kosong

        int jumlahData = JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN; // total seluruh data = 10 x 6 = 60 jawaban
        System.out.println("Rata-rata nilai keseluruhan: " + totalKeseluruhan / jumlahData); // total semua jawaban dibagi jumlah data

        sc.close(); // menutup Scanner untuk melepas sumber daya
    } 
} 

