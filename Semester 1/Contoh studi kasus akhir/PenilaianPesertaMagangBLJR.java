import java.util.Scanner;

public class PenilaianPesertaMagangBLJR {

    public static double inputNilaiValid(Scanner sc, String prompt) {
        double nilai;

        while (true) {
            System.out.print(prompt);
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
        }
    }

    public static double hitungSkorAkhir(double logika, double praktik, double wawancara, double rataProyek) {
        return (0.30 * logika) + (0.30 * praktik) + (0.20 * wawancara) + (0.20 * rataProyek);
    }

    public static String tentukanStatus(double skorAkhir) {
        if (skorAkhir >= 70) {
            return "LOLOS";
        } else {
            return "TIDAK LOLOS";
        }
    }

    public static double cariNilaiTertinggi(double[] nilai) {
        double tertinggi = nilai[0];
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }
        }
        return tertinggi;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAKS_PESERTA = 100;
        String[] namaPeserta = new String[MAKS_PESERTA];
        double[][] nilaiPeserta = new double[MAKS_PESERTA][4];
        double[] nilaiProyek = new double[5];
        int totalPeserta = 0;
        int jumlahLolos = 0;
        int jumlahTidakLolos = 0;
        String lanjut;

        do {
            System.out.println("\n=== INPUT DATA PESERTA KE-" + (totalPeserta + 1) + " ===");
            System.out.print("Nama Peserta : ");
            String nama = sc.nextLine();

            double logika = inputNilaiValid(sc, "Nilai Logika    : ");
            double praktik = inputNilaiValid(sc, "Nilai Praktik   : ");
            double wawancara = inputNilaiValid(sc, "Nilai Wawancara : ");

            double totalProyek = 0;
            for (int i = 0; i < nilaiProyek.length; i++) {
                nilaiProyek[i] = inputNilaiValid(sc, "Nilai Proyek " + (i + 1) + " : ");
                totalProyek += nilaiProyek[i];
            }

            double rataProyek = totalProyek / nilaiProyek.length;
            double skorAkhir = hitungSkorAkhir(logika, praktik, wawancara, rataProyek);
            String status = tentukanStatus(skorAkhir);

            namaPeserta[totalPeserta] = nama;
            nilaiPeserta[totalPeserta][0] = logika;
            nilaiPeserta[totalPeserta][1] = praktik;
            nilaiPeserta[totalPeserta][2] = wawancara;
            nilaiPeserta[totalPeserta][3] = rataProyek;

            System.out.printf("Skor Akhir %s: %.2f | Proyek tertinggi: %.2f | Status: %s\n",
                    nama, skorAkhir, cariNilaiTertinggi(nilaiProyek), status);

            totalPeserta++;
            if (status.equals("LOLOS")) {
                jumlahLolos++;
            } else {
                jumlahTidakLolos++;
            }

            sc.nextLine();
            System.out.print("\nTambah peserta? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y") && totalPeserta < MAKS_PESERTA);

        System.out.println("\n========== REKAP SELEKSI PESERTA MAGANG ==========");
        for (int i = 0; i < totalPeserta; i++) {
            double skorAkhir = hitungSkorAkhir(
                    nilaiPeserta[i][0],
                    nilaiPeserta[i][1],
                    nilaiPeserta[i][2],
                    nilaiPeserta[i][3]);

            System.out.printf("%s -> Skor Akhir: %.2f | Status: %s\n",
                    namaPeserta[i], skorAkhir, tentukanStatus(skorAkhir));
        }

        System.out.println("\nTotal Peserta : " + totalPeserta);
        System.out.println("Jumlah Lolos  : " + jumlahLolos);
        System.out.println("Jumlah Gagal  : " + jumlahTidakLolos);

        sc.close();
    }
}
