import java.util.Scanner;

public class ArraySumAndAverage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sc.nextInt();

        int[] numbers = new int[size];

        int sum = 0;

        for (int i = 0; i < size; i++) {

            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();

            sum += numbers[i];
        }

        double average = (double) sum / size;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);

        sc.close();
    }
}