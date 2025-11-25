import java.io.*;
import java.util.*;

public class MatrixColumnSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ввід розміру матриці
        System.out.print("Введіть розмір матриці n (наприклад, 3): ");
        int n = scanner.nextInt();

        // створюємо матрицю з випадковими числами
        int[][] matrix = getMatrix(n);

        // записуємо матрицю у файл matrix.txt з n
        writeMatrix(n, matrix);

        // показуємо матрицю користувачу (для зручності)
        printMatrix(n, matrix);

        // запитуємо номер стовпця (від 1 до n)
        Integer column = getColumn(n, scanner);
        if (column == null) return;

        // рахуємо суму стовпця
        int sum = getSum(column, n, matrix);

        // записуємо результат у файл result.txt
        writeResultFile(column, sum);

        scanner.close();
    }

    private static void writeResultFile(Integer column, int sum) {
        try (PrintWriter writer = new PrintWriter("result.txt")) {
            writer.println("Сума стовпця " + (column + 1) + ": " + sum);
            System.out.println(" = " + sum);
            System.out.println("\nРезультат записано у файл result.txt");
        } catch (IOException e) {
            System.out.println("Помилка запису результату!");
        }
    }

    private static int getSum(Integer column, int n, int[][] matrix) {
        int sum = 0;
        System.out.print("Стовпець " + (column + 1) + ": ");
        for (int i = 0; i < n; i++) {
            sum += matrix[i][column];
            System.out.print(matrix[i][column] + (i < n -1 ? " + " : ""));
        }
        return sum;
    }

    private static Integer getColumn(int n, Scanner scanner) {
        System.out.print("\nВведіть номер стовпця (від 1 до " + n + "): ");
        int column = scanner.nextInt() - 1; // -1 бо в масиві індекси з 0

        if (column < 0 || column >= n) {
            System.out.println("Помилка: неправильний номер стовпця!");
            return null;
        }
        return column;
    }

    private static void printMatrix(int n, int[][] matrix) {
        System.out.println("\nВаша матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private static void writeMatrix(int n, int[][] matrix) {
        try (PrintWriter writer = new PrintWriter("matrix.txt")) {
            writer.println(n);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    writer.print(matrix[i][j] + " ");
                }
                writer.println();
            }
            System.out.println("Матриця успішно записана у файл matrix.txt");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл!");
        }
    }

    private static int[][] getMatrix(int n) {
        int[][] matrix = new int[n][n];
        Random random = new Random();

        System.out.println("Генеруємо матрицю " + n + "x" + n + " з випадковими числами...");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(20) + 1;
            }
        }
        return matrix;
    }
}