package Advance1.BitManipulation;

/*
# Problem: Single Number II

## Problem Description

Given an array of integers, every element appears thrice except for one, which occurs once.

Find that element that does not appear thrice.

NOTE: Your algorithm should have a linear runtime complexity.

Could you implement it without using extra memory?

---

## Problem Constraints

- 2 <= |A| <= 5 * 10^6
- 0 <= A[i] <= INTMAX

---

## Input Format

The first and only argument of input contains an integer array A.

---

## Output Format

Return a single integer.

---

## Example Input

### Input 1

A = [1, 2, 4, 3, 3, 2, 2, 3, 1, 1]

### Input 2

A = [0, 0, 0, 1]

---

## Example Output

### Output 1

4

### Output 2

1

---

## Example Explanation

### Explanation 1

4 occurs exactly once in Input 1.

### Explanation 2

1 occurs exactly once in Input 2.

*/

// tc - O(32 * n) -- O(n)
// sc - O(1)

public class P12 {
    public int singleNumber(final int[] A) {
        int n = A.length;
        int ans = 0;

        for (int i = 0; i < 32; i++) {
            int m = 1 << i;
            int count = 0;
            for (int j = 0; j < n; j++) {
                if ((A[j] & m) != 0) {
                    count++;
                }
            }

            if (count % 3 != 0) {
                ans = ans | m;
            }
        }

        return ans;
    }
}