package model;
 
/**
 * Representa una matriz numérica bidimensional de enteros.
 */
public class Matrix {
    private final int rows;
    private final int cols;
    private final int[][] data;
 
   
    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new int[rows][cols];
    }
 
    public Matrix(int[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        // Copia defensiva para proteger el estado interno
        this.data = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(data[i], 0, this.data[i], 0, cols);
        }
    }
 
    public int getRows() {
        return rows;
    }
 
    public int getCols() {
        return cols;
    }
 
    public int[][] getData() {
        int[][] copy = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(data[i], 0, copy[i], 0, cols);
        }
        return copy;
    }

    public int getElement(int i, int j) {
        return data[i][j];
    }
   
    public void setElement(int i, int j, int value) {
        this.data[i][j] = value;
    }
 
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int[] row : data) {
            sb.append("[ ");
            for (int val : row) {
                sb.append(String.format("%6d ", val));
            }
            sb.append("]\n");
        }
        return sb.toString();
    }
}