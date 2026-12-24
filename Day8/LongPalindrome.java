package Day8;

import java.util.Scanner;

class LongPalindrome {
    public String longestPalindrome(String s) {
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            String odd = expand(s, i, i);
            if (odd.length() > ans.length())
                ans = odd;

            String even = expand(s, i, i + 1);
            if (even.length() > ans.length())
                ans = even;
        }
        return ans;
    }

    private String expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;// 0-1=-1
            right++;// 0+1=1
        }
        return s.substring(left + 1, right);// 0,1
    }
}

class Main {
    public static void main(String[] args) {
        LongPalindrome lp = new LongPalindrome();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string :");
        String input = sc.nextLine();
        String longestPalindromicSubstring = lp.longestPalindrome(input);
        System.out.println("Longest Palindromic Substring: " + longestPalindromicSubstring);
        sc.close();
    }
}
