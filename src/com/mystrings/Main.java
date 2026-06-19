/**
 * Java program to remove vowels from a String.
 */

package com.mystrings;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a String object.
        String myString = "I am a String.";

        // Calling method removeVowels().
        removeVowels(myString);

    }

    // Method to remove vowels from the String
    public static void removeVowels(String str) {

        // Iterating through the String object.
        for (int index = 0; index < str.length(); index++) {

            // Saving current character.
            char ch = str.charAt(index);

            // Checking characters.
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E'
                    || ch == 'I' || ch == 'O' || ch == 'U') {
                continue;
            }

            // Printing consonants.
            System.out.print(ch);

        }
    }
}