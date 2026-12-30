import java.util.Arrays;
import java.util.Random;

public class MainEksperimenSorting {

    public static void main(String[] args) {
        // 1. Pembangkitan data utama (Studi Kasus 3: Antrean Pasien, 1 - 10.000)
        int jumlahData = 10000;
        Random rand = new Random(42);
        int[] dataUtama = new int[jumlahData];
        int nilaiMinimum = 1;
        int nilaiMaksimum = 10000;

        for (int i = 0; i < jumlahData; i++) {
            dataUtama[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }

        // 2. Daftar ukuran pengujian dan jumlah pengulangan
        int[] ukuranData = {100, 1000, 5000, 10000};
        String[] kondisiData = {"Random", "Ascending", "Descending"};
        int pengulangan = 5;

        // 3. Tampilkan sampel sebelum dan sesudah sorting (verifikasi kebenaran)
        int[] sampel = Arrays.copyOf(dataUtama, 100);
        System.out.println("=== VERIFIKASI KEBENARAN HASIL SORTING (Ukuran 100, Kondisi Random) ===");
        System.out.print("Sebelum Sorting (20 data pertama): ");
        ShellSort.printPartialArray(sampel, 20);

        int[] sampelShell = sampel.clone();
        ShellSort.shellSort(sampelShell);
        System.out.print("Sesudah Shell Sort (20 data pertama): ");
        ShellSort.printPartialArray(sampelShell, 20);

        int[] sampelMerge = sampel.clone();
        MergeSort.sort(sampelMerge);
        System.out.print("Sesudah Merge Sort (20 data pertama): ");
        ShellSort.printPartialArray(sampelMerge, 20);

        System.out.println("Apakah hasil Shell Sort == Merge Sort? " + Arrays.equals(sampelShell, sampelMerge));
        System.out.println();

        // 4. Eksekusi Eksperimen dan Cetak Tabel Hasil
        System.out.println("=== TABEL HASIL EKSPERIMEN SORTING (Rata-rata dari " + pengulangan + " kali uji) ===");
        System.out.printf("%-12s | %-8s | %-12s | %-20s | %-15s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata Waktu (ns)", "Perbandingan");
        System.out.println("-----------------------------------------------------------------------------");

        // Uji semua kombinasi ukuran dan kondisi
        for (int ukuran : ukuranData) {
            // Ambil awalan array utama sesuai panduan
            int[] dataRandom = Arrays.copyOf(dataUtama, ukuran);

            // Buat kondisi Ascending
            int[] dataAscending = dataRandom.clone();
            Arrays.sort(dataAscending);

            // Buat kondisi Descending (balikkan array Ascending)
            int[] dataDescending = new int[ukuran];
            for (int i = 0; i < ukuran; i++) {
                dataDescending[i] = dataAscending[ukuran - 1 - i];
            }

            int[][] semuaKondisi = {dataRandom, dataAscending, dataDescending};

            for (int k = 0; k < kondisiData.length; k++) {
                String kondisi = kondisiData[k];
                int[] dataAsli = semuaKondisi[k];

                // --- Uji Shell Sort ---
                long totalWaktuShell = 0;
                long perbandinganShell = 0;
                for (int r = 0; r < pengulangan; r++) {
                    int[] arrUji = dataAsli.clone(); // Kembalikan ke kondisi awal
                    long startTime = System.nanoTime();
                    ShellSort.shellSort(arrUji);
                    long endTime = System.nanoTime();

                    totalWaktuShell += (endTime - startTime);
                    perbandinganShell = ShellSort.comparisons; // Nilai selalu sama untuk input identik
                }
                long rataWaktuShell = totalWaktuShell / pengulangan;
                System.out.printf("%-12s | %-8d | %-12s | %-20d | %-15d%n",
                        "Shell Sort", ukuran, kondisi, rataWaktuShell, perbandinganShell);

                // --- Uji Merge Sort ---
                long totalWaktuMerge = 0;
                long perbandinganMerge = 0;
                for (int r = 0; r < pengulangan; r++) {
                    int[] arrUji = dataAsli.clone(); // Kembalikan ke kondisi awal
                    long startTime = System.nanoTime();
                    MergeSort.sort(arrUji);
                    long endTime = System.nanoTime();

                    totalWaktuMerge += (endTime - startTime);
                    perbandinganMerge = MergeSort.comparisons;
                }
                long rataWaktuMerge = totalWaktuMerge / pengulangan;
                System.out.printf("%-12s | %-8d | %-12s | %-20d | %-15d%n",
                        "Merge Sort", ukuran, kondisi, rataWaktuMerge, perbandinganMerge);
            }
        }

        System.out.println();

        // 5. Verifikasi cepat Searching (cek indeks & konsistensi hasil)
        int[] sampleAsc = Arrays.copyOf(dataUtama, 100);
        Arrays.sort(sampleAsc);
        int targetTengahSample = sampleAsc[sampleAsc.length / 2];
        int idxBin = BinarySearch.search(sampleAsc, targetTengahSample);
        int idxFib = FibonacciSearch.search(sampleAsc, targetTengahSample);
        int idxTidakAda = BinarySearch.search(sampleAsc, -1);

        System.out.println("=== VERIFIKASI KEBENARAN SEARCHING (Ukuran 100, Ascending) ===");
        System.out.println("Target tengah (" + targetTengahSample + ") -> Binary idx=" + idxBin
                + " (val=" + (idxBin >= 0 ? sampleAsc[idxBin] : -1) + "), Fibonacci idx=" + idxFib
                + " (val=" + (idxFib >= 0 ? sampleAsc[idxFib] : -1) + ")");
        System.out.println("Target tidak ada (-1) -> idx=" + idxTidakAda);
        System.out.println();

        // 6. Eksekusi Eksperimen Searching (Data terurut ascending, target identik)
        System.out.println("=== TABEL HASIL EKSPERIMEN SEARCHING (Rata-rata dari " + pengulangan + " kali uji) ===");
        System.out.printf("%-17s | %-6s | %-15s | %-5s | %-20s | %-12s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Index", "Rata-rata (ns)", "Perbandingan");
        System.out.println("------------------+--------+-----------------+-------+----------------------+-------------");

        String[] labelPosisi = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};

        for (int ukuran : ukuranData) {
            int[] dataAsc = Arrays.copyOf(dataUtama, ukuran);
            Arrays.sort(dataAsc);

            int[] targets = {
                    dataAsc[0],
                    dataAsc[ukuran / 2],
                    dataAsc[ukuran - 1],
                    -1
            };

            for (int t = 0; t < targets.length; t++) {
                int target = targets[t];
                String posisi = labelPosisi[t];

                // --- Uji Binary Search ---
                long totalWaktuBin = 0;
                long perbandinganBin = 0;
                int hasilIdxBin = -1;
                for (int r = 0; r < pengulangan; r++) {
                    long startTime = System.nanoTime();
                    hasilIdxBin = BinarySearch.search(dataAsc, target);
                    long endTime = System.nanoTime();

                    totalWaktuBin += (endTime - startTime);
                    perbandinganBin = BinarySearch.comparisons;
                }
                long rataWaktuBin = totalWaktuBin / pengulangan;
                System.out.printf("%-17s | %-6d | %-15s | %-5d | %-20d | %-12d%n",
                        "Binary Search", ukuran, posisi, hasilIdxBin, rataWaktuBin, perbandinganBin);

                // --- Uji Fibonacci Search ---
                long totalWaktuFib = 0;
                long perbandinganFib = 0;
                int hasilIdxFib = -1;
                for (int r = 0; r < pengulangan; r++) {
                    long startTime = System.nanoTime();
                    hasilIdxFib = FibonacciSearch.search(dataAsc, target);
                    long endTime = System.nanoTime();

                    totalWaktuFib += (endTime - startTime);
                    perbandinganFib = FibonacciSearch.comparisons;
                }
                long rataWaktuFib = totalWaktuFib / pengulangan;
                System.out.printf("%-17s | %-6d | %-15s | %-5d | %-20d | %-12d%n",
                        "Fibonacci Search", ukuran, posisi, hasilIdxFib, rataWaktuFib, perbandinganFib);
            }
        }
    }
}