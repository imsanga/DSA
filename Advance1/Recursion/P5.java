package Advance1.Recursion;

/*
# Problem: Sum of Digits!

## Problem Description

Given a number A, find the sum of its digits using recursion.

---

## Problem Constraints

- 1 <= A <= 10^9

---

## Input Format

The first and only argument is an integer A.

---

## Output Format

Return an integer denoting the sum of digits of the number A.

---

## Example Input

### Input 1

A = 46

### Input 2

A = 11

---

## Example Output

### Output 1

10

### Output 2

2

---

## Example Explanation

### Explanation 1

Sum of digits of 46 = 4 + 6 = 10.

### Explanation 2

Sum of digits of 11 = 1 + 1 = 2.

*/

// TC: O(log A) * O(1) = O(log A)
// SC: O(log A) + O(1) = O(log A)

public class P5 {
    public int solve(int A) {
        if (A == 0) {
            return 0;
        }

        return solve(A / 10) + (A % 10);
    }
}