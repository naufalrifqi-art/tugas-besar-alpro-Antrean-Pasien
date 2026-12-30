public class FibonacciSearch {
    // Variabel penghitung jumlah perbandingan
    public static long comparisons = 0;

    // Prasyarat: arr sudah terurut ascending
    public static int search(int[] arr, int target) {
        comparisons = 0;
        if (arr == null || arr.length == 0) return -1;

        int n = arr.length;
        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm2 + fibMMm1;

        // Cari bilangan Fibonacci terkecil yang >= n
        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1; // Penanda batas indeks yang sudah dilewati dari kiri

        // Bandingkan elemen menggunakan blok Fibonacci sampai habis
        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else {
                comparisons++;
                if (arr[i] > target) {
                    fibM = fibMMm2;
                    fibMMm1 = fibMMm1 - fibMMm2;
                    fibMMm2 = fibM - fibMMm1;
                } else {
                    return i; // Target ditemukan di indeks i
                }
            }
        }

        // Pengecekan elemen terakhir yang tersisa
        if (fibMMm1 == 1 && offset + 1 < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                return offset + 1; // Target ditemukan di offset + 1
            }
        }

        return -1; // Target tidak ditemukan dalam array
    }
}
