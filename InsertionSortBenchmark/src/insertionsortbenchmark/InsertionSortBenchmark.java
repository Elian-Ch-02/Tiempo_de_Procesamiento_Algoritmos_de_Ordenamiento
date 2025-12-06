package insertionsortbenchmark;

import java.util.Random;


public class InsertionSortBenchmark {

    private static final Random rand = new Random(12345); // Semilla fija → resultados idénticos en cada ejecución

    /**
     * Algoritmo Insertion Sort estándar (versión eficiente con desplazamientos)
     * Ventajas sobre versión con swap:
     *   - Menos asignaciones (≈ 3 veces menos en caso peor)
     * Complejidad:
     *   - Mejor caso (ordenado):   O(n) comparaciones, O(n) tiempo
     *   - Caso promedio:           O(n²) comparaciones, O(n²) desplazamientos
     *   - Caso peor (inverso):     O(n²) comparaciones, O(n²) desplazamientos
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Desplazar elementos mayores que key una posición a la derecha
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; // Insertar key en su posición correcta
        }
    }

    /** Genera arreglo con datos aleatorios (0..999999) */
    public static int[] generarArregloAleatorio(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = rand.nextInt(1_000_000);
        }
        return arr;
    }

    /** Genera arreglo ya ordenado ascendentemente → Mejor caso */
    public static int[] generarArregloOrdenado(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = i;
        }
        return arr;
    }

    /** Genera arreglo ordenado descendentemente → Peor caso */
    public static int[] generarArregloInverso(int tam) {
        int[] arr = new int[tam];
        for (int i = 0; i < tam; i++) {
            arr[i] = tam - i;
        }
        return arr;
    }

    // Métodos de medición (uno por escenario)
    public static long medirMejorCaso(int tam, int repeticiones) {
        long total = 0;
        for (int r = 0; r < repeticiones; r++) {
            int[] arr = generarArregloOrdenado(tam);
            long inicio = System.nanoTime();
            insertionSort(arr);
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
            insertionSort(arr);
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
            insertionSort(arr);
            long fin = System.nanoTime();
            total += (fin - inicio);
        }
        return total / repeticiones;
    }

    public static void main(String[] args) {

        int[] tamanos = {100, 500, 1000, 2000, 5000, 10000, 20000};
        int repeticiones = 20;

        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println("    BENCHMARK INSERTION SORT - DEMOSTRACION DE ADAPTATIVIDAD");
        System.out.println("   Mejor caso | Caso aleatorio | Peor caso");
        System.out.println("════════════════════════════════════════════════════════════════");
        System.out.println();
        System.out.printf("%-10s %-18s %-20s %-18s %s%n",
                          "Tamanio n", "Mejor caso (ms)", "Aleatorio (ms)", "Peor caso (ms)", "Ratio Peor/Mejor");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");

        for (int tam : tamanos) {
            long tMejor = medirMejorCaso(tam, repeticiones);
            long tAleatorio = medirCasoAleatorio(tam, repeticiones);
            long tPeor = medirPeorCaso(tam, repeticiones);

            double msMejor = tMejor / 1_000_000.0;
            double msAleatorio = tAleatorio / 1_000_000.0;
            double msPeor = tPeor / 1_000_000.0;
            double ratio = msPeor / msMejor;

            System.out.printf("%-10d %,18.3f %,20.3f %,18.3f   %,8.1fx%n",
                              tam, msMejor, msAleatorio, msPeor, ratio);
        }

        System.out.println("\n─────────────────────────────────────────────────────────────────────────────");
        System.out.println("CONCLUSIONES:");
        System.out.println("• Insertion Sort es ADAPTATIVO: detecta automaticamente datos ordenados");
        System.out.println("• Mejor caso → O(n)   : extremadamente rapido (casi solo lecturas)");
        System.out.println("• Caso aleatorio → O(n^2) pero con constante pequenias");
        System.out.println("• Peor caso → O(n^2) con maximo numero de desplazamientos");
        System.out.println("• El ratio Peor/Mejor crece linealmente ≈ n/2 → prueba clara de adaptatividad");
        System.out.println("• Mucho mas eficiente que Bubble Sort en todos los casos reales");
        System.out.println("• Por eso se usa en TimSort (Java, Python) para tramos pequenios o casi ordenados");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");
    }
}
