import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("        PALINDROME CHECKER APP        ");
        System.out.println("======================================");
        System.out.println("Version: 1.0");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        String processed = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        boolean isPalindrome = true;

        for (int i = 0; i < processed.length() / 2; i++) {
            if (processed.charAt(i) != processed.charAt(processed.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println();
        System.out.println("Is it a Palindrome? : " + isPalindrome);
        scanner.close();
    }
}