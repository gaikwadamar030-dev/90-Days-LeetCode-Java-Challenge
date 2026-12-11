// Problem: 412. Fizz Buzz
// Link: https://leetcode.com/problems/fizz-buzz/
// Approach: For loop and conditional statements.
// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)
// Output Space Complexity: O(n)

import java.util.*;

class FizzBuzz {
    public List<String> fizzBuzz(int n) {

        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }

        return result;
    }
}
