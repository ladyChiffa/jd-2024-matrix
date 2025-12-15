import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    public static void fillRandom(int[][] matrix) {
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix[i][j] = random.nextInt(256);
            }
        }
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static int[][] rotateMatrix(int[][] matrix, int angle) {
        int[][] matrixRotated = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (angle == 90) matrixRotated[i][j] = matrix[SIZE - 1 - j][i];
                if (angle == 180) matrixRotated[i][j] = matrix[SIZE - 1 - i][SIZE - 1 - j];
                if (angle == 270) matrixRotated[i][j] = matrix[j][SIZE - 1 - i];
            }
        }
        return matrixRotated;
    }

    public static void main(String[] args) {
        int[][] colors = new int[SIZE][SIZE];
        fillRandom(colors);
        System.out.println("ПЕРВОНАЧАЛЬНАЯ МАТРИЦА");
        printMatrix(colors);

        Scanner s = new Scanner(System.in);
        System.out.println();
        System.out.print("Введите угол поворота (90, 180, 270): ");
        int angle = s.nextInt();

        int[][] colorsRotated = rotateMatrix(colors, angle);
        System.out.println();
        System.out.println("ПОВЕРНУТАЯ МАТРИЦА");
        printMatrix(colorsRotated);
    }
}
