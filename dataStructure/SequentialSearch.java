package dataStructure;

public class SequentialSearch {

    public int[] sequentialSearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return new int[] { -1, 0 }; // gak ada data
        }

        int iterations = 0;

        for (int i = 0; i < arr.length; i++) {
            iterations++;
            if (arr[i] == target) {
                // index ketemu + jumlah iterasi
                return new int[] { i, iterations };
            }
        }

        // kalau gak ketemu
        return new int[] { -1, iterations };
    }
}
