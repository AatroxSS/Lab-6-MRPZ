import java.util.Random;

public class Matrix {
    private int[][] data;
    private int size;

    public Matrix(int size) {
        this.size = size;
        this.data = new int[size][size];
    }

    public void fillRandom() {
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                data[i][j] = rand.nextInt(10);
            }
        }
    }

    public int getSize() { return size; }
    public int getValue(int i, int j) { return data[i][j]; }
    public void setValue(int i, int j, int value) { data[i][j] = value; }

    public static Matrix add(Matrix m1, Matrix m2) {
        int n = m1.getSize();
        Matrix result = new Matrix(n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result.setValue(i, j, m1.getValue(i, j) + m2.getValue(i, j));
            }
        }
        return result;
    }

    public static Matrix multiply(Matrix m1, Matrix m2) {
        int n = m1.getSize();
        Matrix result = new Matrix(n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int sum = 0;
                for (int k = 0; k < n; k++) {
                    sum += m1.getValue(i, k) * m2.getValue(k, j);
                }
                result.setValue(i, j, sum);
            }
        }
        return result;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.printf("%5d", data[i][j]);
            }
            System.out.println();
        }
    }
}
