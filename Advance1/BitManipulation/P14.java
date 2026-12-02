package Advance1.BitManipulation;

/*
# Problem: Subarrays with OR 1

## Problem Description

You are given a binary array A of length N where each element is either 0 or 1.

Your task is to count the number of subarrays where the bitwise OR of all the elements in the subarray is 1.

---

## Problem Constraints

- 1 <= N <= 10^4
- A[i] is either 0 or 1

---

## Input Format

The first and only argument is an integer array where each element is either 0 or 1.

---

## Output Format

Return a single integer representing the number of subarrays where the bitwise OR is 1.

---

## Example Input

### Input 1

A = [0, 0, 1, 1, 0]

### Input 2

A = [0, 0, 0]

---

## Example Output

### Output 1

11

### Output 2

0

---

## Example Explanation

### Explanation 1

The subarrays with OR = 1 are:

[0, 0, 1], [0, 0, 1, 1], [1], [1], [1, 1], [1, 0], [1, 1, 0], [0, 0, 1, 1, 0], [0, 1], [0, 1, 1], [0, 1, 1, 0].

### Explanation 2

There is no subarray whose bitwise OR is 1.

*/

// tc - O(n)
// sc - O(1)

public class P14 {
    public int subarraysWithOR1(int[] A) {
        int n = A.length;
        int countOfZero = 0, ansOfZero = 0;

        for (int i = 0; i < n; i++) {
            if (A[i] == 0) {
                countOfZero++;
            } else if (countOfZero > 0) {
                ansOfZero += (countOfZero * (countOfZero + 1)) / 2;
                countOfZero = 0;
            }
        }

        if (countOfZero > 0) {
            ansOfZero += (countOfZero * (countOfZero + 1)) / 2;
        }

        int totalSubarr = (n * (n + 1)) / 2;

        return totalSubarr - ansOfZero;
    }
}