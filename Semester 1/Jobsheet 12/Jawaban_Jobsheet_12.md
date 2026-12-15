# Jawaban Jobsheet 12 -- Fungsi 1

**Mata Kuliah Dasar Pemrograman 2026 -- Politeknik Negeri Malang**

## Percobaan 1: Fungsi Tanpa Parameter

**1. Apakah fungsi tanpa parameter harus bertipe `void`?**

Tidak. Fungsi tanpa parameter boleh menggunakan tipe lain seperti `int`
atau `String` jika mengembalikan nilai dengan perintah `return`.

**2. Perbedaan memanggil `Menu()` tiga kali dan menulis perintah
langsung?**

Dengan fungsi, isi menu cukup ditulis sekali lalu dipanggil berulang.
Kode menjadi lebih singkat, mudah dibaca, dan mudah diperbaiki.

**3. Apa yang terjadi jika `static` dihapus dari `Menu()`?**

Program mengalami error karena `main` bersifat `static`, sedangkan
fungsi non-static harus dipanggil melalui objek.

**4. Apa yang terjadi jika `Menu()` dipindahkan ke bawah `main`?**

Hasil program tetap sama. Letak deklarasi fungsi tidak menentukan urutan
eksekusi; program berjalan sesuai urutan pemanggilan di `main`.

## Percobaan 2: Fungsi dengan Parameter

**1. Apa kegunaan parameter `namaPelanggan` dan `isMember`?**

Parameter menerima data dari pemanggil. `namaPelanggan` menentukan nama
sapaan, sedangkan `isMember` menentukan apakah diskon member
ditampilkan.

**2. Apa perbedaan parameter dan argumen?**

Parameter adalah variabel pada deklarasi fungsi, sedangkan argumen
adalah nilai yang dikirim saat fungsi dipanggil. Contoh: pada
`Menu(String namaPelanggan, boolean isMember)`, parameter adalah
`namaPelanggan` dan `isMember`; pada `Menu("Andi", true)`, argumennya
`"Andi"` dan `true`.

**3. Apa akibat pemanggilan `Menu()` dan `Menu(true, "Andi")`?**

Keduanya error. `Menu()` tidak mengirim dua argumen yang dibutuhkan,
sedangkan `Menu(true, "Andi")` memiliki urutan tipe data yang salah.
Jumlah, urutan, dan tipe argumen harus sesuai dengan parameter.

**4. Bagaimana modifikasi fungsi dengan jam kunjung dan Scanner?**

Tambahkan parameter `jamKunjung` bertipe `int`. Jika jam kunjung 14--16,
tampilkan pesan diskon 20%. Di `main`, gunakan `Scanner` untuk membaca
nama, status member, dan jam kunjung, lalu kirimkan sesuai urutan
parameter. Jika Budi adalah member dan datang pukul 15, kedua pesan
diskon akan tampil.

**5. Apa output fungsi `ubahNama()` dan mengapa?**

``` text
Di dalam fungsi: Tamu
Di main: Andi
```

Nilai di `main` tidak berubah karena Java menggunakan *pass by value*.
Fungsi menerima salinan nilai, sehingga perubahan pada parameter tidak
mengubah variabel asal.

## Percobaan 3: Fungsi dengan Nilai Kembalian

**1. Apa tipe kembalian dan kegunaan parameter
`hitungTotalHargaNoAbsen`?**

Tipe kembaliannya `int`. Parameter `pilihanMenu` menentukan nomor menu,
sedangkan `banyakItem` menentukan jumlah pesanan. Nilai kembalian
diperlukan jika hasil fungsi akan digunakan lagi; jika hanya menampilkan
teks, fungsi dapat bertipe `void`.

**2. Apa akibat tidak menyimpan nilai kembalian dan menghapus
`return`?**

Jika hasil fungsi tidak disimpan, program tetap berjalan tetapi hasilnya
tidak dapat digunakan. Jika `return hargaTotal;` dihapus, terjadi error
karena fungsi bertipe selain `void` wajib mengembalikan nilai.

**3. Apa yang terjadi jika memasukkan menu 7 dan 0?**

Keduanya menyebabkan `ArrayIndexOutOfBoundsException`. Array hanya
memiliki indeks 0--5, sedangkan menu 7 menjadi indeks 6 dan menu 0
menjadi indeks -1. Periksa nomor menu agar hanya menerima pilihan 1--6.
Untuk beberapa jenis pesanan, gunakan perulangan dan jumlahkan setiap
total hingga pengguna memasukkan kode berhenti.

**4. Bagaimana cara kerja fungsi
`hitungDiskon(int total, String kodePromo, boolean isMember)`?**

Kode `DISKON50` memberi diskon 50%, `DISKON30` memberi 30%, dan kode
lain dianggap tidak valid. Member mendapat tambahan diskon 10%. Fungsi
mengembalikan nominal diskon. Contoh: total Rp100.000 dengan promo 50%
dan status member mendapat diskon Rp60.000, sehingga membayar Rp40.000.
Hitung nominal dengan rumus `total * persen / 100`.

## Percobaan 4: Fungsi Varargs

**1. Apa arti `String... namaPengunjung`?**

`String...` adalah *varargs*, yaitu parameter yang dapat menerima nol,
satu, atau banyak argumen String. Jika tidak diberi argumen, program
tetap berjalan dan daftar nama kosong.

**2. Bagaimana membuktikan varargs diperlakukan sebagai array?**

Varargs dapat diakses dengan `length`, digunakan dalam perulangan
*for-each*, dan menerima array `String[]` secara langsung. Jadi, varargs
diperlakukan sebagai array di dalam fungsi.

**3. Apa aturan posisi parameter varargs?**

Varargs harus menjadi parameter terakhir dan hanya boleh ada satu
varargs dalam satu fungsi. Jika diletakkan sebelum parameter lain,
program akan error.

**4. Bagaimana kerja fungsi `hitungTotalBelanja(int... harga)`?**

Fungsi menjumlahkan seluruh nilai pada varargs lalu mengembalikan
totalnya. Contoh hasil: `15000` = Rp15.000; `15000, 20000, 22000` =
Rp57.000; dan `15000, 20000, 22000, 12000, 10000` = Rp79.000.

## Percobaan 5: Fungsi versus Tanpa Fungsi

**1. Apa hasil saat panjang = 4, lebar = 3, dan tinggi = 5?**

Kedua versi menghasilkan luas persegi panjang 12 dan volume balok 60.
Pada versi fungsi, `hitungLuas()` menghitung luas, lalu hasilnya
digunakan oleh `hitungVolume()` untuk menghitung volume.

**2. Apa output program `LacakFungsi`?**

``` text
8 6 4 2
3 1
```

`kali2(3)` menghasilkan 6, sedangkan `tambah(6, kali2(1))` menghasilkan
8. Fungsi `cetak()` menampilkan bilangan dengan pengurangan 2 sampai
nilainya tidak lebih dari 0.

**3. Apakah urutan argumen `hitungVolume` berpengaruh?**

Untuk perkalian, urutan argumen tidak mengubah hasil karena sifat
komutatif. Namun, pada pengurangan, pembagian, atau perhitungan lain,
pertukaran argumen dapat mengubah hasil. Kesalahan logika seperti ini
bisa tidak terdeteksi compiler jika tipe datanya tetap sesuai.

**4. Bagaimana kerja `hitungLuasPermukaanBalok(int p, int l, int t)`?**

Fungsi menghitung luas permukaan dengan rumus `2 * (p*l + p*t + l*t)`.
Contoh hasil:

  Balok     Panjang   Lebar   Tinggi   Luas Permukaan   Volume
  ------- --------- ------- -------- ---------------- --------
  1               4       3        5               94       60
  2               6       2        7              136       84
  3              10       5        3              190      150

Versi dengan fungsi lebih ringkas karena rumus cukup ditulis sekali dan
dapat digunakan kembali. Jika ada kesalahan, perbaikan cukup dilakukan
pada satu fungsi.
