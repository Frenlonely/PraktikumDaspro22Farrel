import java.util.Scanner; // mengimpor Scanner untuk input keyboard

public class Kafe22Farrel { 

    public static void Menu(String namaPelanggan, boolean isMember) { // fungsi menampilkan menu
        System.out.println("Selamat datang, " + namaPelanggan + "!"); // menyapa pelanggan
        if (isMember) { // jika member
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!"); // info diskon member
        } // akhir if
        System.out.println("===== MENU RESTO KAFE ====="); // judul menu
        System.out.println("1. Kopi Hitam - Rp 15,000"); // menu 1
        System.out.println("2. Cappuccino - Rp 20,000"); // menu 2
        System.out.println("3. Latte - Rp 22,000"); // menu 3
        System.out.println("4. Teh Tarik - Rp 12,000"); // menu 4
        System.out.println("5. Roti Bakar - Rp 10,000"); // menu 5
        System.out.println("6. Mie Goreng - Rp 18,000"); // menu 6
        System.out.println("=========================="); // garis penutup
    } // akhir fungsi Menu

    // fungsi bernilai kembalian bertipe int: menghitung harga satu jenis menu x jumlah porsi
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000}; // array harga menu, indeks 0 = menu 1

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem; // harga menu (indeks = nomor - 1) dikali jumlah porsi
        return hargaTotal; // mengembalikan hasil ke pemanggil
    } // akhir fungsi hitungTotalHargaNoAbsen

    // fungsi mengembalikan nominal diskon (bukan harga akhir)
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0; // persentase diskon total, awalnya 0

        if (kodePromo.equals("DISKON50")) { // jika kode promo DISKON50
            persen += 50; // tambah diskon 50%
        } else if (kodePromo.equals("DISKON30")) { // jika kode promo DISKON30
            persen += 30; // tambah diskon 30%
        } else if (!kodePromo.equals("")) { // jika kode diisi tetapi bukan dua kode di atas
            System.out.println("Kode promo invalid"); // beri tahu kode tidak valid, tanpa diskon promo
        } // akhir pengecekan kode promo

        if (isMember) { // jika pelanggan member
            persen += 10; // tambahan diskon member 10%
        } // akhir if member

        return total * persen / 100; // kalikan dulu baru bagi agar hasil int tidak terpotong jadi 0
    } // akhir fungsi hitungDiskon

    public static void main(String[] args) { // fungsi utama
        Scanner sc = new Scanner(System.in); // membuat objek Scanner

        System.out.print("Nama pelanggan: "); // meminta nama
        String nama = sc.nextLine(); // membaca nama
        System.out.print("Member? (y/n): "); // meminta status member
        boolean member = sc.nextLine().equalsIgnoreCase("y"); // true jika jawaban y

        Menu(nama, member); // menampilkan daftar menu

        int totalBayar = 0; // menampung total seluruh pesanan

        while (true) { // perulangan agar bisa memesan lebih dari satu jenis menu
            System.out.print("\nMasukkan nomor menu (0 untuk selesai): "); // meminta nomor menu
            int pilihanMenu = sc.nextInt(); // membaca nomor menu

            if (pilihanMenu == 0) { // jika pengguna mengetik 0
                break; // keluar dari perulangan
            } // akhir if selesai

            if (pilihanMenu < 1 || pilihanMenu > 6) { // validasi: nomor di luar 1 sampai 6
                System.out.println("Menu tidak tersedia"); // tolak input
                continue; // kembali ke awal perulangan tanpa menghitung
            } // akhir validasi

            System.out.print("Masukkan jumlah item yang ingin dipesan: "); // meminta jumlah porsi
            int banyakItem = sc.nextInt(); // membaca jumlah porsi

            int subtotal = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem); // menyimpan nilai kembalian fungsi
            totalBayar += subtotal; // menambahkan ke total keseluruhan
            System.out.println("Subtotal: Rp" + subtotal); // menampilkan subtotal menu ini
        } // akhir while

        sc.nextLine(); // membuang sisa newline setelah nextInt()
        System.out.print("Kode promo (kosongkan jika tidak ada): "); // meminta kode promo
        String kodePromo = sc.nextLine(); // membaca kode promo

        int diskon = hitungDiskon(totalBayar, kodePromo, member); // menghitung nominal diskon
        int bayar = totalBayar - diskon; // total yang harus dibayar

        System.out.println("\nTotal harga          : Rp" + totalBayar); // menampilkan total harga
        System.out.println("Besar diskon         : Rp" + diskon); // menampilkan nominal diskon
        System.out.println("Total yang dibayar   : Rp" + bayar); // menampilkan total akhir

        sc.close(); // menutup Scanner
    } 
} 