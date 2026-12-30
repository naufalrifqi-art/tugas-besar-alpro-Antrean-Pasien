public class BinarySearch {
    // Variabel penghitung jumlah perbandingan
    public static long comparisons = 0;

    // Prasyarat: arr sudah terurut ascending
    public static int search(int[] arr, int target) {
        comparisons = 0;
        if (arr == null || arr.length == 0) return -1;

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) { // Ulangi selama rentang pencarian masih valid
            int mid = left + (right - left) / 2;

            comparisons++;
            if (arr[mid] == target) {
                return mid; // Target ditemukan, kembalikan ke indeksnya
            }

            comparisons++;
            if (arr[mid] < target) {
                left = mid + 1; // Target lebih besar, geser batas kiri ke kanan mid
            } else {
                right = mid - 1; // Target lebih kecil, geser batas kanan ke kiri mid
            }
        }

        return -1; // Target tidak ditemukan dalam array
    }
}
