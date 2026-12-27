import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== TEXT TOOLKIT =====");
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Analyze All");
            System.out.println("2. Reverse Text");
            System.out.println("3. Check Palindrome");
            System.out.println("4. Count Vowels");
            System.out.println("5. Find Longest Word");
            System.out.println("6. Word Frequency");
            System.out.println("7. Enter New Sentence");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                choice = -1;
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    analyzeAll(text);
                    break;
                case 2:
                    System.out.println("Reversed Text: " + reverseText(text));
                    break;
                case 3:
                    System.out.println("Palindrome: " + checkPalindrome(text));
                    break;
                case 4:
                    System.out.println("Vowel Count: " + countVowels(text));
                    break;
                case 5:
                    System.out.println("Longest Word: " + findLongestWord(text));
                    break;
                case 6:
                    System.out.print("Enter word to search: ");
                    String word = sc.nextLine();
                    System.out.println("Word Frequency: " + countWord(text, word));
                    break;
                case 7:
                    System.out.print("Enter a new sentence: ");
                    text = sc.nextLine();
                    System.out.println("Sentence updated successfully!");
                    break;
                case 0:
                    System.out.println("Thank you for using Text Toolkit!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 0);
        sc.close();
    }

    public static void analyzeAll(String text) {
        System.out.println("\n===== TEXT ANALYSIS RESULTS =====");
        System.out.println("Reversed Text: " + reverseText(text));
        System.out.println("Palindrome: " + checkPalindrome(text));
        System.out.println("Vowel Count: " + countVowels(text));
        System.out.println("Longest Word: " + findLongestWord(text));
    }

    public static String reverseText(String text) {
        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    public static String checkPalindrome(String text) {
        String clean = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        if (clean.isEmpty()) {
            return "No valid characters to check.";
        }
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
        String[] words = text.trim().split("\\s+");
        String longest = "";
        for (int i = 0; i < words.length; i++) {
            String cleanWord = words[i].replaceAll("[^a-zA-Z0-9]", "");
            if (cleanWord.length() > longest.length()) {
                longest = cleanWord;
            }
        }
        return longest;
    }

    public static int countWord(String text, String searchWord) {
        if (searchWord.trim().isEmpty()) {
            return 0;
        }
        String[] words = text.toLowerCase().split("[^a-z0-9]+");
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(searchWord.trim().toLowerCase())) {
                count++;
            }
        }
        return count;
    }
}
