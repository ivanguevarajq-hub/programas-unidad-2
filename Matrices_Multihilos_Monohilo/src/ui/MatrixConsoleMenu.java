package ui;
 
import model.Matrix;
import service.MatrixCalculator;
import validation.MatrixValidator;
 
import java.util.Scanner;
 
public class MatrixConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
 
    public void start() {
        int option;
        do {
            printMenu();
            option = readInt("Seleccione una opcion: ");
 
            if (option >= 1 && option <= 3) {
                executeOperationFlow(option);
            } else if (option == 4) {
                System.out.println("Saliendo del programa. ¡Hasta luego!");
            } else {
                System.out.println("Opcion invalida. Intente nuevamente.");
            }
        } while (option != 4);
    }
 
    private void printMenu() {
        System.out.println("\n========================================");
        System.out.println("   SISTEMA DE OPERACIONES DE MATRICES");
        System.out.println("========================================");
        System.out.println("1. Sumar Matrices (MonoHilo vs MultiHilo)");
        System.out.println("2. Restar Matrices (MonoHilo vs MultiHilo)");
        System.out.println("3. Multiplicar Matrices (MonoHilo vs MultiHilo)");
        System.out.println("4. Salir");
    }
 
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  Entrada invalida: ingrese un numero entero.");
            }
        }
    }
 
    private int[] readDimensions(String matrixName) {
        System.out.println("\n--- Dimensiones de la " + matrixName + " ---");
        while (true) {
            int rows = readInt("Ingrese numero de filas: ");
            int cols = readInt("Ingrese numero de columnas: ");
            try {
                MatrixValidator.validatePositiveDimension(rows, cols);
                return new int[]{rows, cols};
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage());
            }
        }
    }
 
    private Matrix readElements(String matrixName, int rows, int cols) {
        Matrix matrix = new Matrix(rows, cols);
        System.out.println("\n--- Elementos de la " + matrixName + " (" + rows + "x" + cols + ") ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix.setElement(i, j, readInt("Elemento [" + i + "][" + j + "]: "));
            }
        }
        return matrix;
    }
 
    private void executeOperationFlow(int option) {
        try {
            int[] dimA = readDimensions("Matriz A");
            int[] dimB = readDimensions("Matriz B");
 
            if (option == 3) {
                MatrixValidator.validateMultiplicationCompatibility(dimA[1], dimB[0]);
            } else {
                MatrixValidator.validateAdditionCompatibility(dimA[0], dimA[1], dimB[0], dimB[1]);
            }
 
            Matrix matrixA = readElements("Matriz A", dimA[0], dimA[1]);
            Matrix matrixB = readElements("Matriz B", dimB[0], dimB[1]);
 
            System.out.println("\nMatriz A ingresada:\n" + matrixA);
            System.out.println("Matriz B ingresada:\n" + matrixB);
 
            long startTime, endTime;
            Matrix resultMono;
            Matrix resultMulti;
            long timeMono;
            long timeMulti;
            int hilos;
 
            switch (option) {
                case 1: 
                    System.out.println("--- Ejecutando SUMA ---");
                    hilos = MatrixCalculator.hilosSumaResta(matrixA.getRows());
 
                    startTime = System.nanoTime();
                    resultMono = MatrixCalculator.sumarMonoHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMono = endTime - startTime;
 
                    startTime = System.nanoTime();
                    resultMulti = MatrixCalculator.sumarMultiHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMulti = endTime - startTime;
                    break;
 
                case 2: 
                    System.out.println("--- Ejecutando RESTA ---");
                    hilos = MatrixCalculator.hilosSumaResta(matrixA.getRows());
 
                    startTime = System.nanoTime();
                    resultMono = MatrixCalculator.restarMonoHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMono = endTime - startTime;
 
                    startTime = System.nanoTime();
                    resultMulti = MatrixCalculator.restarMultiHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMulti = endTime - startTime;
                    break;
 
                default: 
                    int pares = matrixA.getRows() * matrixB.getCols();
                    hilos = MatrixCalculator.hilosMultiplicacion(matrixA.getRows(), matrixB.getCols());
                    System.out.println("--- Ejecutando MULTIPLICACION (retardo de 2 s por par fila/columna) ---");
                    System.out.println("Pares fila/columna a calcular: " + pares);
                    System.out.println("Tiempo mono hilo esperado: ~" + (pares * 2) + " s. Por favor espere...");
 
                    startTime = System.nanoTime();
                    resultMono = MatrixCalculator.multiplicarMonoHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMono = endTime - startTime;
 
                    startTime = System.nanoTime();
                    resultMulti = MatrixCalculator.multiplicarMultiHilo(matrixA, matrixB);
                    endTime = System.nanoTime();
                    timeMulti = endTime - startTime;
                    break;
            }
 
            printResults(resultMono, timeMono, resultMulti, timeMulti, hilos);
 
        } catch (Exception e) {
            System.out.println("\n[ERROR DE VALIDACION O EJECUCION]: " + e.getMessage());
        }
    }
 
    private void printResults(Matrix resMono, long timeMonoNs, Matrix resMulti, long timeMultiNs, int hilos) {
        System.out.println("\n---------------- RESULTADOS ----------------");
        System.out.println("Resultado MONOHILO:");
        System.out.println(resMono);
        System.out.printf("Tiempo MonoHilo : %.4f ms | %.3f s | %d ns%n%n",
                timeMonoNs / 1_000_000.0, timeMonoNs / 1_000_000_000.0, timeMonoNs);
 
        System.out.println("Resultado MULTIHILO:");
        System.out.println(resMulti);
        System.out.printf("Tiempo MultiHilo: %.4f ms | %.3f s | %d ns%n",
                timeMultiNs / 1_000_000.0, timeMultiNs / 1_000_000_000.0, timeMultiNs);
 
        System.out.println("\nHilos usados en MultiHilo : " + hilos);
        System.out.println("NUcleos logicos del equipo: " + Runtime.getRuntime().availableProcessors());
        if (timeMultiNs > 0) {
            System.out.printf("Aceleracion (speedup)     : %.2fx%n", (double) timeMonoNs / timeMultiNs);
        }
        System.out.println("--------------------------------------------");
    }
}