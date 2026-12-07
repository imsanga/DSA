package Advance1.BitManipulation;

/*
# Problem: Strange Equality

## Problem Description

Given an integer A.

Two numbers, X and Y, are defined as follows:

- X is the greatest number smaller than A such that the XOR sum of X and A is the same as the sum of X and A.
- Y is the smallest number greater than A, such that the XOR sum of Y and A is the same as the sum of Y and A.

Find and return the XOR of X and Y.

NOTE 1: XOR of X and Y is defined as X ^ Y, where '^' is the BITWISE XOR operator.

NOTE 2: Your code will be run against a maximum of 100000 test cases.

---

## Problem Constraints

- 1 <= A <= 10^9

---

## Input Format

The first and only argument is an integer A.

---

## Output Format

Return an integer denoting the XOR of X and Y.

---

## Example Input

A = 5

---

## Example Output

10

---

## Example Explanation

The value of X will be 2 and the value of Y will be 8.

The XOR of 2 and 8 is 10.

*/

// tc - O(32) -- O(1)
// sc - O(1)

public class P17 {
    public int solve(int A) {
        int x = 0, bit = 0;

        // find x
        while (A > 0) {
            int m = 1 << bit;
            if (A % 2 == 0) {
                x = x | m;
            }

            bit++;
            A /= 2;
        }

        // find y
        int y = 1 << bit;

        return x ^ y;
    }
}