# Text Toolkit – Java

A menu-driven Java console application that performs different text-analysis operations on a user-provided sentence.

The application provides four basic text tools and an additional word frequency feature, allowing users to analyze their text through a simple interactive menu.

## Features

1. **Analyze All:** Displays all four main text-analysis results together.
2. **Reverse Text:** Reverses the entered sentence using StringBuilder.
3. **Palindrome Checker:** Checks whether the sentence is a palindrome, ignoring spaces, punctuation, and letter case.
4. **Vowel Counter:** Counts the total number of vowels (a, e, i, o, u).
5. **Longest Word Finder:** Finds the longest word in the sentence while ignoring punctuation.
6. **Word Frequency:** Counts how many times a particular word appears in the sentence.
7. **Update Sentence:** Allows users to enter a new sentence without restarting the application.

## Technologies Used

- Java
- Scanner Class
- String and StringBuilder
- Loops and Conditional Statements
- Methods
- String Manipulation

## How to Run

**Prerequisites:** Java JDK installed on your system.

1. Clone the repository:

   ```bash
   git clone <repository-url>
   ```

2. Navigate to the project directory:

   ```bash
   cd Text-Toolkit
   ```

3. Compile the Java file:

   ```bash
   javac Main.java
   ```

4. Run the application:

   ```bash
   java Main
   ```

## Sample Output

```text
===== TEXT TOOLKIT =====
Enter a sentence: Madam, I'm Adam!

===== MENU =====
1. Analyze All
2. Reverse Text
3. Check Palindrome
4. Count Vowels
5. Find Longest Word
6. Word Frequency
7. Enter New Sentence
0. Exit

Enter your choice: 1

===== TEXT ANALYSIS RESULTS =====
Reversed Text: !madA m'I ,madaM
Palindrome: Yes, it is a Palindrome
Vowel Count: 5
Longest Word: Madam
```

## Learning Outcomes

Through this project, I practiced:

- Working with Java Strings and StringBuilder.
- Implementing string reversal and palindrome logic.
- Using loops and conditional statements.
- Breaking a program into reusable methods.
- Handling user input through a menu-driven interface.
- Processing words while handling punctuation and different letter cases.

## Future Improvements

- Add title case conversion.
- Display the frequency of every word in the sentence.
- Support more advanced text statistics.

---

**Project:** Text Toolkit  
**Language:** Java  
**Type:** Console-Based Application
