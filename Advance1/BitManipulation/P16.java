package Advance1.BitManipulation;

/*
# Problem: Subarray OR

## Problem Description

You are given an array of integers A of size N.

The value of a subarray is defined as the BITWISE OR of all elements in it.

Return the sum of values of all subarrays of A modulo (10^9 + 7).

---

## Problem Constraints

- 1 <= N <= 10^5
- 1 <= A[i] <= 10^8

---

## Input Format

The first argument is the integer array A.

---

## Output Format

Return the sum of the values of all subarrays of A modulo (10^9 + 7).

---

## Example Input

### Input 1

A = [1, 2, 3, 4, 5]

### Input 2

A = [7, 8, 9, 10]

---

## Example Output

### Output 1

71

### Output 2

110

---

## Example Explanation

### Explanation 1

Value([1]) = 1

Value([1, 2]) = 3

Value([1, 2, 3]) = 3

Value([1, 2, 3, 4]) = 7

Value([1, 2, 3, 4, 5]) = 7

Value([2]) = 2

Value([2, 3]) = 3

Value([2, 3, 4]) = 7

Value([2, 3, 4, 5]) = 7

Value([3]) = 3

Value([3, 4]) = 7

Value([3, 4, 5]) = 7

Value([4]) = 4

Value([4, 5]) = 5

Value([5]) = 5

Sum of all these values = 71.

### Explanation 2

The sum of values of all subarrays is 110.

*/

// tc - O(32 * n) -- O(n)
// sc - O(1)

public class P16 {
    public int solve(int[] A) {
        int n = A.length;
        long ans = 0;
        long mod = 1000000007;

        for (int i = 0; i < 32; i++) {
            int m = 1 << i;
            long count = 0, ansOfZero = 0;
            for (int j = 0; j < n; j++) {
                if ((A[j] & m) == 0) {
                    count++;
                } else if (count > 0) {
                    ansOfZero += (count * (count + 1)) / 2;
                    count = 0;
                }
            }

            if (count > 0) {
                ansOfZero += (count * (count + 1)) / 2;
            }

            long totalSubArr = ((long) n * (n + 1)) / 2;
            long totalSubArrBit = totalSubArr - ansOfZero;
            long contribution = totalSubArrBit * m;

            ans += contribution;
        }

        return (int) (ans % mod);
    }
}