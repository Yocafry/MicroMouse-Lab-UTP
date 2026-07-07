package pe.utp.micromouse.student;

/** STUB opcional: ordene resultados experimentales por pasos o eficiencia usando Quick Sort. */
public final class StudentQuickSortResults {
    
    private StudentQuickSortResults() { }

    public static void sortBySteps(int[] values) {
        if (values == null || values.length == 0) {
            return;
        }
        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
