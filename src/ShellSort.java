public class ShellSort {
    // Variabel penghitung jumlah perbandingan
    public static long comparisons = 0;

    public static void shellSort(int[] arr) {
        comparisons = 0; // Reset penghitung setiap kali sorting dimulai
        int n = arr.length;

        // Start with a large gap, then reduce it step by step
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Perform a "gapped" insertion sort for this gap size
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                // Shift earlier elements that are greater than temp
                while (j >= gap) {
                    comparisons++; // Menghitung setiap perbandingan arr[j - gap] dengan temp
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                    } else {
                        break; // Berhenti jika elemen sudah pada posisi yang benar
                    }
                }
                // Place temp in its correct position
                arr[j] = temp;
            }
        }
    }

    // Utility function untuk menampilkan sebagian data array
    public static void printPartialArray(int[] arr, int limit) {
        int count = Math.min(arr.length, limit);
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
        if (arr.length > limit) {
            System.out.print("... (total " + arr.length + " data)");
        }
        System.out.println();
    }
}