package dataStructure;

public class BubbleSort {

    public int[] bubbleSort(int[] arr, int iteration) {
        // Kalau array kosong/null langsung return
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Kalau iterasi negatif -> return array tanpa perubahan
        if (iteration < 0) {
            return arr;
        }

        int n = arr.length;

        // Iterasi gak boleh lebih dari n-1
        int maxIteration = n - 1;
        if (iteration > maxIteration) {
            iteration = maxIteration;
        }

        // Bubble sort sesuai jumlah iterasi
        for (int i = 0; i < iteration; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }
}
