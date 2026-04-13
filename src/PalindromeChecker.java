 import java.util.Scanner;

    public class PalindromeChecker {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Введите строку: ");
            String input = scanner.nextLine();
            scanner.close();

            if (isPalindrome(input)) {
                System.out.println("Строка является палиндромом.");
            } else {
                System.out.println("Строка НЕ является палиндромом.");
            }
        }

        public static boolean isPalindrome(String s) {
            String cleaned = s.toLowerCase().replaceAll("[^a-zа-яё0-9]", "");
            String reversed = new StringBuilder(cleaned).reverse().toString();
            return cleaned.equals(reversed);
        }
    }