import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.print("Enter student name " + i + ": ");
            studentNames.add(sc.nextLine());
        }

        System.out.println("Student Names:");

        for (String name : studentNames) {

            System.out.println(name);
        }

        sc.close();
    }
}