import java.util.Scanner;
import java.text.DecimalFormat;

public class T3AlgoProg {
    public static void main(String[] args) {
        // 1. DEKLARASI VARIABEL DAN ARRAY
        try (Scanner input = new Scanner(System.in)) {
            DecimalFormat kursIndonesia = new DecimalFormat("Rp #,###");
            
            // Array Gaji Pokok (Golongan A=Indeks 0, B=Indeks 1, C=Indeks 2)
            int[] arrayGaji = {5000000, 6500000, 9500000};
            
            // Array Persentase Lembur (1 Jam=Indeks 0, s/d >=5 Jam=Indeks 4)
            int[] arrayPersenLembur = {30, 32, 34, 36, 38};

            String golongan;
            int jamLembur;
            long gajiPokok = 0;
            double uangLembur = 0;
            double totalGaji = 0;

            // 2. INPUT DATA
            System.out.println("--- Program Hitung Gaji Karyawan ---");
            System.out.print("Masukkan Golongan (A/B/C): ");
            golongan = input.next();

            System.out.print("Masukkan Jam Lembur (Angka): ");
            jamLembur = input.nextInt();

            // 3. LOGIKA MENENTUKAN GAJI POKOK (Berdasarkan Golongan)
            // Menggunakan IF untuk menentukan indeks array gaji
            if (golongan.equalsIgnoreCase("A")) {
                gajiPokok = arrayGaji[0]; // Ambil indeks 0
            } else if (golongan.equalsIgnoreCase("B")) {
                gajiPokok = arrayGaji[1]; // Ambil indeks 1
            } else if (golongan.equalsIgnoreCase("C")) {
                gajiPokok = arrayGaji[2]; // Ambil indeks 2
            } else {
                System.out.println("Golongan tidak valid!");
                System.exit(0); // Keluar program jika salah input
            }

            // 4. LOGIKA MENENTUKAN UANG LEMBUR (Berdasarkan Jam)
            // Jika lembur > 0, hitung pakai array persen
            if (jamLembur > 0) {
                int indeksPersen;

                // Menentukan indeks array persen berdasarkan jam
                if (jamLembur == 1) {
                    indeksPersen = 0; // 30%
                } else if (jamLembur == 2) {
                    indeksPersen = 1; // 32%
                } else if (jamLembur == 3) {
                    indeksPersen = 2; // 34%
                } else if (jamLembur == 4) {
                    indeksPersen = 3; // 36%
                } else {
                    // Jika >= 5 jam
                    indeksPersen = 4; // 38%
                }

                // Rumus: (Persen / 100) * Gaji Pokok
                // Kita bagi 100.0 agar hasilnya desimal (double)
                uangLembur = (arrayPersenLembur[indeksPersen] / 100.0) * gajiPokok;
            }

            // 5. HITUNG TOTAL DAN TAMPILKAN OUTPUT
            totalGaji = gajiPokok + uangLembur;

            System.out.println("\n--- Hasil Perhitungan ---");
            System.out.println("Golongan      : " + golongan.toUpperCase());
            System.out.println("Gaji Pokok    : " + kursIndonesia.format(gajiPokok));
            System.out.println("Jam Lembur    : " + jamLembur + " Jam");
            System.out.println("Uang Lembur   : " + kursIndonesia.format(uangLembur));
            System.out.println("---------------------------");
            System.out.println("Total Gaji    : " + kursIndonesia.format(totalGaji));
        }
    }
}