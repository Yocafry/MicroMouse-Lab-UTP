package pe.utp.micromouse.student;

/** STUB opcional: ordene resultados experimentales por pasos o eficiencia usando Shell Sort. */
public final class StudentShellSortResults {
    
    private StudentShellSortResults() { }

    public static void sortBySteps(int[] values) {
        if (values == null || values.length == 0) {
            return;
        }

        int n = values.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            
            for (int i = gap; i < n; i++) {
                int temp = values[i];
                int j;

                for (j = i; j >= gap && values[j - gap] > temp; j -= gap) {
                    values[j] = values[j - gap];
                }

                values[j] = temp;
            }
        }
    }
}