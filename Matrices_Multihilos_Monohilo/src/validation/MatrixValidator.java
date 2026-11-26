package validation;
 
import model.Matrix;
 
/**
 * Valida dimensiones, entradas y compatibilidad entre matrices.
 */
public class MatrixValidator {

    public static void validatePositiveDimension(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Las dimensiones de la matriz deben ser mayores a cero.");
        }
    }

    public static void validateAdditionCompatibility(int rowsA, int colsA, int rowsB, int colsB) {
        if (rowsA != rowsB || colsA != colsB) {
            throw new IllegalArgumentException(
                    "Para sumar o restar, las matrices deben tener exactamente las mismas dimensiones.");
        }
    }

    public static void validateAdditionCompatibility(Matrix a, Matrix b) {
        validateAdditionCompatibility(a.getRows(), a.getCols(), b.getRows(), b.getCols());
    }
 
    public static void validateMultiplicationCompatibility(int colsA, int rowsB) {
        if (colsA != rowsB) {
            throw new IllegalArgumentException(
                    "Para multiplicar, el numero de columnas de la Matriz A debe ser igual al numero de filas de la Matriz B.");
        }
    }
 
    public static void validateMultiplicationCompatibility(Matrix a, Matrix b) {
        validateMultiplicationCompatibility(a.getCols(), b.getRows());
    }
}