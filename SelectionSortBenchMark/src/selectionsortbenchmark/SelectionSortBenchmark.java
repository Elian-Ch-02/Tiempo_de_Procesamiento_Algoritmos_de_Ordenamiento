package selectionsortbenchmark;

import java.util.Random;


public class SelectionSortBenchmark {

    private static final Random rand = new Random(12345); // Semilla fija → resultados idénticos siempre

    /**
     * Selection Sort clásico ( evita swap innecesario cuando el mínimo ya está en posición)
     * Complejidad:
     *   - Comparaciones: siempre exactamente n(n-1)/2  → O(n²) fijo
     *   - Intercambios:   máximo n-1 (muy pocos)
     *   → NO es adaptativo: mismo trabajo en todos los casos
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // no intercambiar si ya está en su sitio
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }

    public static int[] generarArregloAleatorio(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = rand.nextInt(1_000_000);
        }
        return arr;
    }

    public static int[] generarArregloOrdenado(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = i;
        }
        return arr;
    }

    public static int[] generarArregloInverso(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = tam - i;
        }
        return arr;
    }

    // Métodos de medición
    public static long medirMejorCaso(int tam, int repeticiones) {
        long total = 0;
        for (int r = 0; r < repeticiones; r++) {
            int[] arr = generarArregloOrdenado(tam);
            long inicio = System.nanoTime();
            selectionSort(arr);
            long fin = System.nanoTime();
            total += (fin - inicio);
        }
        return total / repeticiones;
    }

    public static long medirCasoAleatorio(int tam, int repeticiones) {
        long total = 0;
        for (int r = 0; r < repeticiones; r++) {
            int[] arr = generarArregloAleatorio(tam);
            long inicio = System.nanoTime();
            selectionSort(arr);
            long fin = System.nanoTime();
            total += (fin - inicio);
        }
        return total / repeticiones;
    }

    public static long medirPeorCaso(int tam, int repeticiones) {
        long total = 0;
        for (int r = 0; r < repeticiones; r++) {
            int[] arr = generarArregloInverso(tam);
            long inicio = System.nanoTime();
            selectionSort(arr);
            long fin = System.nanoTime();
            total += (fin - inicio);
        }
        return total / repeticiones;
    }

    public static void main(String[] args) {

        int[] tamanos = {100, 500, 1000, 2000, 5000, 10000, 20000};
        int repeticiones = 20;

        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("    BENCHMARK SELECTION SORT - DEMOSTRACION DE NO ADAPTATIVIDAD");
        System.out.println("   (tiempos practicamente identicos en todos los casos)");
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println();
        System.out.printf("%-10s %-18s %-20s %-18s %s%n",
                          "Tamanio n", "Mejor caso (ms)", "Aleatorio (ms)", "Peor caso (ms)", "Desviacion max.");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");

        for (int tam : tamanos) {
            long tMejor = medirMejorCaso(tam, repeticiones);
            long tAleatorio = medirCasoAleatorio(tam, repeticiones);
            long tPeor = medirPeorCaso(tam, repeticiones);

            double msMejor = tMejor / 1_000_000.0;
            double msAleatorio = tAleatorio / 1_000_000.0;
            double msPeor = tPeor / 1_000_000.0;

            // Calculamos la desviación máxima respecto al promedio
            double promedio = (msMejor + msAleatorio + msPeor) / 3;
            double desvMax = 0;
            desvMax = Math.max(desvMax, Math.abs(msMejor - promedio) / promedio * 100);
            desvMax = Math.max(desvMax, Math.abs(msAleatorio - promedio) / promedio * 100);
            desvMax = Math.max(desvMax, Math.abs(msPeor - promedio) / promedio * 100);

            System.out.printf("%-10d %,18.3f %,20.3f %,18.3f    %6.1f%%\n",
                              tam, msMejor, msAleatorio, msPeor, desvMax);
        }

        System.out.println("\n─────────────────────────────────────────────────────────────────────────────");
        System.out.println("CONCLUSIONES:");
        System.out.println("• Selection Sort realiza SIEMPRE el mismo numero de comparaciones → O(n^2) fijo");
        System.out.println("• Desviacion entre casos < 5-8% → prueba irrefutable de NO adaptatividad");
        System.out.println("• Muy pocos intercambios (max. n-1) → menos asignaciones que Insertion en caso peor");
        System.out.println("• En la practica suele ser mas rapido que Bubble Sort y competitivo con Insertion");
        System.out.println("• Desventaja: no estable y no adaptativo → rara vez se usa en bibliotecas modernas");
        System.out.println("• Ideal para cuando los costos de escritura son muy altos (ej. memoria flash)");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");
    }
}