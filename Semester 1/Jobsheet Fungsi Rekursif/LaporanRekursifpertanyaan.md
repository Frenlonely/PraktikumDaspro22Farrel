# Laporan Praktikum Dasar Pemrograman - Jobsheet 14 (Fungsi Rekursif)

---

## 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

### Pertanyaan & Jawaban

1. **Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian Base Case dan Recursion Call pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.**
   - **Fungsi rekursif** adalah fungsi yang memanggil dirinya sendiri di dalam blok kode fungsi tersebut untuk menyelesaikan suatu permasalahan dengan cara memecahnya menjadi sub-masalah yang lebih kecil dan serupa.
   - **Base Case:**
     ```java
     if (n == 0) {
         return (1);
     }
     ```
     *Kegunaan:* Sebagai kondisi berhenti (*stopping condition*) agar pemanggilan fungsi tidak berjalan terus-menerus tanpa henti, sekaligus mengembalikan nilai dasar faktorial ($0! = 1$).
   - **Recursion Call:**
     ```java
     return (n * faktorialRekursif(n - 1));
     ```
     *Kegunaan:* Memanggil kembali fungsi `faktorialRekursif` dengan argumen yang diperkecil (`n - 1`) agar nilai parameter secara bertahap mendekati *base case*.

2. **Jalankan program dengan nilai `n = 0`, `1`, dan `5`. Bandingkan hasil dari fungsi `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.**
   - **Perbandingan Hasil:**
     | Nilai `n` | `faktorialRekursif(n)` | `faktorialIteratif(n)` |
     | :---: | :---: | :---: |
     | `0` | `1` | `1` |
     | `1` | `1` | `1` |
     | `5` | `120` | `120` |
     
     Kedua fungsi menghasilkan nilai keluaran yang **sama persis**.
   - **Perbedaan Alur Eksekusi:**
     - `faktorialRekursif()` menumpuk pemanggilan fungsi ke dalam *call stack* dari nilai `n` turun hingga mencapai *base case* `n == 0` (**fase ekspansi**), kemudian mengalikan nilai-nilainya secara berurutan saat kembali ke pemanggil awal (**fase substitusi**).
     - `faktorialIteratif()` hanya dieksekusi dalam satu kali pemanggilan fungsi menggunakan perulangan `for`, yang langsung mengalikan variabel akumulator `faktor` dari `n` turun hingga `1`.

3. **Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`. Kemudian jalankan program untuk memeriksa hasilnya.**
   - **Fase Ekspansi (Pemanggilan Maju):**
     - `faktorialRekursif(4)` -> `4 * faktorialRekursif(3)`
     - `faktorialRekursif(3)` -> `3 * faktorialRekursif(2)`
     - `faktorialRekursif(2)` -> `2 * faktorialRekursif(1)`
     - `faktorialRekursif(1)` -> `1 * faktorialRekursif(0)`
     - `faktorialRekursif(0)` -> `return 1` *(Base Case tercapai)*
   - **Fase Substitusi (Pengembalian Nilai):**
     - `faktorialRekursif(1)` -> `1 * 1 = 1`
     - `faktorialRekursif(2)` -> `2 * 1 = 2`
     - `faktorialRekursif(3)` -> `3 * 2 = 6`
     - `faktorialRekursif(4)` -> `4 * 6 = 24`
   - **Output Program:** `24`

4. **Ubah Recursion Call dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan `n = 5`. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kode program tersebut.**
   - **Penyebab `StackOverflowError`:** Karena nilai parameter terus bertambah (`5 -> 6 -> 7 -> ...`), kondisi berhenti (*base case*) `n == 0` tidak akan pernah tercapai. Pemanggilan fungsi terjadi terus-menerus tanpa henti (*infinite recursion*) hingga kapasitas memori *call stack* Java penuh.
   - **Perbaikan Kode Program (`Percobaan1.java`):**
     ```java
     public class Percobaan1 {
         static int faktorialRekursif(int n) {
             if (n <= 0) { // Base Case (sekaligus pengaman jika n <= 0)
                 return (1);
             } else {
                 return (n * faktorialRekursif(n - 1)); // Recursion Call dikembalikan ke n - 1
             }
         }

         static int faktorialIteratif(int n) {
             int faktor = 1;
             for (int i = n; i >= 1; i--) {
                 faktor = faktor * i;
             }
             return faktor;
         }

         public static void main(String[] args) {
             System.out.println(faktorialRekursif(5));
             System.out.println(faktorialIteratif(5));
         }
     }
     ```

---

## 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

### Pertanyaan & Jawaban

1. **Pada Percobaan2, jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian Base Case dan Recursion Call pada fungsi tersebut.**
   - Pemanggilan fungsi rekursif `hitungPangkat()` berhenti ketika nilai parameter pangkat `y` bernilai `0` (`y == 0`).
   - **Base Case:**
     ```java
     if (y == 0) {
         return (1);
     }
     ```
   - **Recursion Call:**
     ```java
     return (x * hitungPangkat(x, y - 1));
     ```

2. **Prediksi hasil pemanggilan `hitungPangkat(5, 0)` dan `hitungPangkat(0, 5)`, kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.**
   - `hitungPangkat(5, 0)` menghasilkan **`1`**, karena langsung memenuhi *base case* `y == 0` dan mengembalikan `1` (sesuai sifat eksponen $5^0 = 1$).
   - `hitungPangkat(0, 5)` menghasilkan **`0`**, karena dieksekusi menjadi `0 * 0 * 0 * 0 * 0 * 1 = 0` (sesuai sifat eksponen $0^5 = 0$).

3. **Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: `hitungPangkat(2, 5)` dicetak `2x2x2x2x2x1 = 32`.**
   ```java
   static int hitungPangkat(int x, int y) {
       if (y == 0) {
           System.out.print("1 = ");
           return (1);
       } else {
           System.out.print(x + "x");
           return (x * hitungPangkat(x, y - 1));
       }
   }
   ```

4. **Buatlah fungsi `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.**
   - **Kode Lengkap (`Percobaan2.java`):**
     ```java
     import java.util.Scanner;

     public class Percobaan2 {
         static int hitungPangkat(int x, int y) {
             if (y == 0) {
                 System.out.print("1 = ");
                 return (1);
             } else {
                 System.out.print(x + "x");
                 return (x * hitungPangkat(x, y - 1));
             }
         }

         static int hitungPangkatIteratif(int x, int y) {
             int hasil = 1;
             for (int i = 1; i <= y; i++) {
                 hasil *= x;
             }
             return hasil;
         }

         public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);
             int bilangan, pangkat;

             System.out.print("Bilangan yang dihitung: ");
             bilangan = sc.nextInt();
             System.out.print("Pangkat: ");
             pangkat = sc.nextInt();

             System.out.print("Rekursif : ");
             System.out.println(hitungPangkat(bilangan, pangkat));
             System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));

             sc.close();
         }
     }
     ```
   - **Perbandingan Hasil:** Saat diuji dengan `bilangan = 2` dan `pangkat = 5`, kedua fungsi menghasilkan nilai yang sama yaitu **`32`**.

---

## 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

### Pertanyaan & Jawaban

1. **Pada Percobaan3, tunjukkan bagian Base Case dan Recursion Call pada fungsi `hitungLaba()` serta jelaskan kegunaan masing-masing.**
   - **Base Case:**
     ```java
     if (tahun == 0) {
         return (saldo);
     }
     ```
     *Kegunaan:* Menghentikan pemanggilan rekursif ketika sisa durasi investasi mencapai `0` tahun dan mengembalikan nilai `saldo` awal.
   - **Recursion Call:**
     ```java
     return (1.11 * hitungLaba(saldo, tahun - 1));
     ```
     *Kegunaan:* Mengalikan saldo investasi tahun sebelumnya dengan `1.11` (saldo + laba 11%) secara berulang sambil mengurangi parameter `tahun` sebesar `1` hingga mencapai *base case*.

2. **Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000, 3)`, kemudian jalankan program untuk memeriksa hasilnya.**
   - **Fase Ekspansi (Pemanggilan Maju):**
     - `hitungLaba(100000, 3)` -> `1.11 * hitungLaba(100000, 2)`
     - `hitungLaba(100000, 2)` -> `1.11 * hitungLaba(100000, 1)`
     - `hitungLaba(100000, 1)` -> `1.11 * hitungLaba(100000, 0)`
     - `hitungLaba(100000, 0)` -> `return 100000.0` *(Base Case tercapai)*
   - **Fase Substitusi (Pengembalian Nilai):**
     - `hitungLaba(100000, 1)` -> `1.11 * 100000.0 = 111000.0`
     - `hitungLaba(100000, 2)` -> `1.11 * 111000.0 = 123210.0`
     - `hitungLaba(100000, 3)` -> `1.11 * 123210.0 = 136763.1`
   - **Output Program:** `136763.1`

3. **Prediksi hasil pemanggilan `hitungLaba(100000, 0)` dan `hitungLaba(100000, 1)`, kemudian buktikan dengan menjalankan program.**
   - `hitungLaba(100000, 0)` menghasilkan **`100000.0`**, karena langsung memenuhi *base case* `tahun == 0` sehingga saldo belum bertambah laba.
   - `hitungLaba(100000, 1)` menghasilkan **`111000.0`**, karena mengalami 1 kali perhitungan laba tahunan (`1.11 * 100000.0`).

4. **Modifikasi fungsi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 3 tahun. Bandingkan hasilnya.**
   - **Kode Program Modifikasi (`Percobaan3.java`):**
     ```java
     import java.util.Scanner;

     public class Percobaan3 {
         static double hitungLaba(double saldo, int tahun, double persenLaba) {
             if (tahun == 0) {
                 return (saldo);
             } else {
                 double pengali = 1 + (persenLaba / 100.0);
                 return (pengali * hitungLaba(saldo, tahun - 1, persenLaba));
             }
         }

         public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);

             System.out.print("Jumlah saldo awal: ");
             double saldoAwal = sc.nextDouble();
             System.out.print("Lamanya investasi (tahun): ");
             int tahun = sc.nextInt();
             System.out.print("Persentase laba (%): ");
             double persenLaba = sc.nextDouble();

             System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
             System.out.println(hitungLaba(saldoAwal, tahun, persenLaba));

             sc.close();
         }
     }
     ```
   - **Perbandingan Hasil (Saldo Awal `100000`, Lama `3` Tahun):**
     | Persentase Laba | Rumus Majemuk | Saldo Akhir |
     | :---: | :---: | :---: |
     | **5%** | $100000 \times (1.05)^3$ | `115762.5` |
     | **10%** | $100000 \times (1.10)^3$ | `133100.0` |
     
     Persentase laba 10% menghasilkan selisih keuntungan lebih besar sebesar `Rp17.337,5` dibandingkan persentase laba 5% karena perhitungan laba bersifat majemuk (*compound*) setiap tahunnya.
