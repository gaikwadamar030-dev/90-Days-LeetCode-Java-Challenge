// Problem: 9. Palindrome Number
// Link: https://leetcode.com/problems/palindrome-number/
// Approach: Reverse the number and compare.
// Time Complexity: O(log n)
// Space Complexity: O(1)

class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int original = x;
        long rev = 0;

        while (x > 0) {
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }

        return original == rev;
    }
}
