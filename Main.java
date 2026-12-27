import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== TEXT TOOLKIT =====");
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        System.out.println("\n===== RESULTS =====");
        System.out.println("Reversed Text: " + reverseText(text));
        System.out.println("Palindrome: " + checkPalindrome(text));
        System.out.println("Vowel Count: " + countVowels(text));
        System.out.println("Longest Word: " + findLongestWord(text));
        sc.close();
    }

    public static String reverseText(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    public static String checkPalindrome(String text) {
        String clean = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        String reversed = reverseText(clean);
        if (clean.equals(reversed)) {
            return "Yes, it is a Palindrome";
        } else {
            return "No, it is not a Palindrome";
        }
    }

    public static int countVowels(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static String findLongestWord(String text) {
        String[] words = text.split("\\s+");
        String longest = "";
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "");
            if (cleanWord.length() > longest.length()) {
                longest = cleanWord;
            }
        }
        return longest;
    }
}
