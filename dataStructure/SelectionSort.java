package dataStructure;

public class SelectionSort {

    public int[] selectionSort(int[] arr, int iteration) {
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Kalau iteration negatif, gak usah sorting
        if (iteration < 0) {
            return arr;
        }

        int n = arr.length;

        // Iterasi maksimal selection sort itu n-1
        int maxIteration = n - 1;
        if (iteration > maxIteration) {
            iteration = maxIteration;
        }

        // Selection sort sampai sejumlah iteration
        for (int i = 0; i < iteration; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // swap elemen
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        return arr;
    }
}
