package Advance1.Recursion;

/*
# Problem: Is Magic?

## Problem Description

Given a number A, check if it is a magic number or not.

A number is said to be a magic number if the sum of its digits is calculated till a single digit recursively by adding the sum of the digits after every addition.

If the single digit comes out to be 1, then the number is a magic number.

---

## Problem Constraints

- 1 <= A <= 10^9

---

## Input Format

The first and only argument is an integer A.

---

## Output Format

Return 1 if the given number is magic; otherwise, return 0.

---

## Example Input

### Input 1

A = 83557

### Input 2

A = 1291

---

## Example Output

### Output 1

1

### Output 2

0

---

## Example Explanation

### Explanation 1

Sum of digits of 83557 = 28

Sum of digits of 28 = 10

Sum of digits of 10 = 1.

The single digit is 1, so it is a magic number. Return 1.

### Explanation 2

Sum of digits of 1291 = 13

Sum of digits of 13 = 4

The single digit is not 1, so it is not a magic number. Return 0.

*/

// tc: O(logA) * O(1) => O(logA)
// sc: O(logA) + O(1) => O(logA)

public class P10 {
    public int solve(int A) {
        int ans = sumOfDigits(A);

        if (ans < 10) {
            if (ans == 1) {
                return 1;
            } else {
                return 0;
            }
        }

        return solve(ans);

    }

    public int sumOfDigits(int x) {
        if (x == 0) {
            return 0;
        }

        return sumOfDigits(x / 10) + (x % 10);
    }
}