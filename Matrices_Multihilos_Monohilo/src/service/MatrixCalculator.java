package service;
 
import model.Matrix;
import validation.MatrixValidator;
 
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
 

public class MatrixCalculator {
 
    private static final long RETARDO_MS = 2000;
 
    private static final int MAX_HILOS_MULTIPLICACION = 64;
 
    public static int hilosSumaResta(int filas) {
        return Math.min(filas, Runtime.getRuntime().availableProcessors());
    }
 
    public static int hilosMultiplicacion(int filasA, int columnasB) {
        return Math.min(filasA * columnasB, MAX_HILOS_MULTIPLICACION);
    }
 
    public static Matrix sumarMonoHilo(Matrix a, Matrix b) {
        MatrixValidator.validateAdditionCompatibility(a, b);
        int rows = a.getRows();
        int cols = a.getCols();
        Matrix result = new Matrix(rows, cols);
 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.setElement(i, j, a.getElement(i, j) + b.getElement(i, j));
            }
        }
        return result;
    }
 
    public static Matrix sumarMultiHilo(Matrix a, Matrix b) {
        MatrixValidator.validateAdditionCompatibility(a, b);
        int rows = a.getRows();
        int cols = a.getCols();
        Matrix result = new Matrix(rows, cols);
 
        try (ExecutorService executor = Executors.newFixedThreadPool(hilosSumaResta(rows))) {
            for (int i = 0; i < rows; i++) {
                final int fila = i;
                executor.execute(() -> {
                    for (int j = 0; j < cols; j++) {
                        result.setElement(fila, j, a.getElement(fila, j) + b.getElement(fila, j));
                    }
                });
            }
        } 
        return result;
    }
 
    public static Matrix restarMonoHilo(Matrix a, Matrix b) {
        MatrixValidator.validateAdditionCompatibility(a, b);
        int rows = a.getRows();
        int cols = a.getCols();
        Matrix result = new Matrix(rows, cols);
 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.setElement(i, j, a.getElement(i, j) - b.getElement(i, j));
            }
        }
        return result;
    }
 
    public static Matrix restarMultiHilo(Matrix a, Matrix b) {
        MatrixValidator.validateAdditionCompatibility(a, b);
        int rows = a.getRows();
        int cols = a.getCols();
        Matrix result = new Matrix(rows, cols);
 
        try (ExecutorService executor = Executors.newFixedThreadPool(hilosSumaResta(rows))) {
            for (int i = 0; i < rows; i++) {
                final int fila = i;
                executor.execute(() -> {
                    for (int j = 0; j < cols; j++) {
                        result.setElement(fila, j, a.getElement(fila, j) - b.getElement(fila, j));
                    }
                });
            }
        }
        return result;
    }
 
    public static Matrix multiplicarMonoHilo(Matrix a, Matrix b) {
        MatrixValidator.validateMultiplicationCompatibility(a, b);
        int rowsA = a.getRows();
        int colsA = a.getCols();
        int colsB = b.getCols();
        Matrix result = new Matrix(rowsA, colsB);
 
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                calcularPar(a, b, result, i, j, colsA);
            }
        }
        return result;
    }
 
    public static Matrix multiplicarMultiHilo(Matrix a, Matrix b) {
        MatrixValidator.validateMultiplicationCompatibility(a, b);
        int rowsA = a.getRows();
        int colsA = a.getCols();
        int colsB = b.getCols();
        Matrix result = new Matrix(rowsA, colsB);
 
        try (ExecutorService executor =
                     Executors.newFixedThreadPool(hilosMultiplicacion(rowsA, colsB))) {
            for (int i = 0; i < rowsA; i++) {
                for (int j = 0; j < colsB; j++) {
                    final int fila = i;
                    final int columna = j;
                    executor.execute(() -> calcularPar(a, b, result, fila, columna, colsA));
                }
            }
        }
        return result;
    }
 
    private static void calcularPar(Matrix a, Matrix b, Matrix result, int i, int j, int colsA) {
        int sum = 0;
        for (int k = 0; k < colsA; k++) {
            sum += a.getElement(i, k) * b.getElement(k, j);
        }
        result.setElement(i, j, sum);
 
        try {
            Thread.sleep(RETARDO_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}