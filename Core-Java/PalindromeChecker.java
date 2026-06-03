import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String cleanedText = text.replaceAll("[^a-zA-Z0-9]", "")
                                 .toLowerCase();

        String reversed = new StringBuilder(cleanedText)
                                 .reverse()
                                 .toString();

        if (cleanedText.equals(reversed)) {
            System.out.println("The string is a palindrome");
        } else {
            System.out.println("The string is not a palindrome");
        }

        sc.close();
    }
}

