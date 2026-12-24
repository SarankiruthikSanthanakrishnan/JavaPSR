package Day7;

import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        int vowel = 0, consonant = 0;
        System.out.println("enter your name");
        str = sc.next();
        str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' ||
                    str.charAt(i) == 'e' ||
                    str.charAt(i) == 'i' ||
                    str.charAt(i) == 'o' ||
                    str.charAt(i) == 'u') {
                vowel++;
            } else {
                consonant++;
            }
        }
        System.out.print("Vowel Count " + vowel + "\nConsonant Count " + consonant);
        sc.close();

    }
}
