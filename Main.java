import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============= РОБОТА З КОЛЕКЦІЄЮ LINKEDLIST =============");

        System.out.print("Введіть розмірність квадратної матриці (N): ");
        int n = scanner.nextInt();

        System.out.print("Введіть кількість матриць у кожному списку (K): ");
        int k = scanner.nextInt();

        LinkedList<Matrix> listA = new LinkedList<>();
        LinkedList<Matrix> listB = new LinkedList<>();
        LinkedList<Matrix> sumList = new LinkedList<>();
        LinkedList<Matrix> productList = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            Matrix mA = new Matrix(n);
            mA.fillRandom();
            listA.add(mA);

            Matrix mB = new Matrix(n);
            mB.fillRandom();
            listB.add(mB);
        }

        for (int i = 0; i < k; i++) {
            Matrix matrixA = listA.get(i);
            Matrix matrixB = listB.get(i);

            Matrix sumMatrix = Matrix.add(matrixA, matrixB);
            sumList.add(sumMatrix);

            // Множення
            Matrix prodMatrix = Matrix.multiply(matrixA, matrixB);
            productList.add(prodMatrix);
        }

        System.out.println("\n================ РЕЗУЛЬТАТИ ОПЕРАЦІЙ ================");
        for (int i = 0; i < k; i++) {
            System.out.println("\n---> Пара матриць #" + (i + 1) + " <---");

            System.out.println("Матриця A:");
            listA.get(i).print();

            System.out.println("\nМатриця B:");
            listB.get(i).print();

            System.out.println("\nСУМА (A + B):");
            sumList.get(i).print();

            System.out.println("\nДОБУТОК (A * B):");
            productList.get(i).print();

            System.out.println("-----------------------------------------------------");
        }

        scanner.close();
    }
}
