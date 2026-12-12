package com.samcosta.basics;

public class StringsBasics {

    public static void run() {
        String literal = "Hello";
        String sameLiteral = "Hello";
        String object = new String("Hello");
        System.out.println("literal == sameLiteral: " + (literal == sameLiteral));
        System.out.println("literal == object: " + (literal == object));
        System.out.println("literal.equals(object): " + literal.equals(object));

        String text = "  Java Automation Testing  ";
        String trimmed = text.trim();
        System.out.println("trim: '" + trimmed + "'");
        System.out.println("length: " + trimmed.length());
        System.out.println("charAt(0): " + trimmed.charAt(0));
        System.out.println("indexOf(\"Automation\"): " + trimmed.indexOf("Automation"));
        System.out.println("substring(5, 15): " + trimmed.substring(5, 15));
        System.out.println("toUpperCase: " + trimmed.toUpperCase());
        System.out.println("replace: " + trimmed.replace("Testing", "Framework"));
        System.out.println("contains(\"Java\"): " + trimmed.contains("Java"));

        System.out.print("split by space: ");
        for (String word : trimmed.split(" ")) {
            System.out.print("[" + word + "] ");
        }
        System.out.println();

        System.out.println("reverse of 'Rahul': " + reverse("Rahul"));
        System.out.println("Is 'madam' a palindrome? " + isPalindrome("madam"));
        System.out.println("Is 'java' a palindrome? " + isPalindrome("java"));
        System.out.println("Vowels in 'automation': " + countVowels("automation"));
        System.out.println("Occurrences of 't' in 'automation testing': "
                + countChar("automation testing", 't'));
    }

    public static String reverse(String input) {
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }
        return reversed;
    }

    public static boolean isPalindrome(String input) {
        return input.equalsIgnoreCase(reverse(input));
    }

    public static int countVowels(String input) {
        int count = 0;
        for (char c : input.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }

    public static int countChar(String input, char target) {
        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }
}
