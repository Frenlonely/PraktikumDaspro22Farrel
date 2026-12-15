
import java.util.Scanner;

public class Pegawai_22 {

    public static double cariJamTerbanyak(double[] jamKerja) {
        double terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    public static String tentukanStatusLembur(double totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();

        input.nextLine();

        String[] nama = new String[jumlahPegawai];
        double[][] jamKerja = new double[jumlahPegawai][5];

        double[] totalHari = new double[5];

        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.println("\n=== DATA PEGAWAI KE-" + (i + 1) + " ===");

            System.out.print("Nama pegawai: ");
            nama[i] = input.nextLine();

            double totalJam = 0;

            for (int j = 0; j < 5; j++) {

                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    double jam = input.nextDouble();

                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        totalJam += jam;
                        totalHari[j] += jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }

            double terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\n--- HASIL PEGAWAI ---");
            System.out.println("Nama                 : " + nama[i]);
            System.out.println("Total jam kerja      : " + totalJam);
            System.out.println("Jam kerja terbanyak  : " + terbanyak);
            System.out.println("Status               : " + status);

            input.nextLine();
        }

        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");

        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + " : " + totalHari[j]);

            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }

        System.out.println("\nHari dengan total jam kerja tertinggi adalah hari ke-"
                + (hariTertinggi + 1));

        input.close();
    }
}
