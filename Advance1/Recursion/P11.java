package Advance1.Recursion;

/*
# Problem: Check Palindrome using Recursion

## Problem Description

Write a recursive function that checks whether string A is a palindrome or not.

Return 1 if the string A is a palindrome; otherwise, return 0.

Note: A palindrome is a string that reads the same forward and backward.

---

## Problem Constraints

- 1 <= |A| <= 50000
- String A consists only of lowercase letters.

---

## Input Format

The first and only argument is a string A.

---

## Output Format

Return 1 if the string A is a palindrome; otherwise, return 0.

---

## Example Input

### Input 1

A = "naman"

### Input 2

A = "strings"

---

## Example Output

### Output 1

1

### Output 2

0

---

## Example Explanation

### Explanation 1

"naman" is a palindrome string, so return 1.

### Explanation 2

"strings" is not a palindrome, so return 0.

*/
// A.length() = n
// tc: O(n) * O(n) (string conacatenation) => O(n^2)
// sc: O(n) + O(n^2) (string conacatenation) => O(n^2)

public class P11 {
    public int solve(String A) {
        String temp = palindromeStr(A, 0);

        if (temp.equals(A)) {
            return 1;
        } else {
            return 0;
        }
    }

    public String palindromeStr(String x, int i) {

        if (i == x.length()) {
            return "";
        }

        return palindromeStr(x, i + 1) + x.charAt(i);
    }
}