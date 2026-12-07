package Advance1.BitManipulation;

/*
# Problem: Min XOR Value

## Problem Description

Given an integer array A of N integers, find the pair of integers in the array which have the minimum XOR value.

Report the minimum XOR value.

---

## Problem Constraints

- 2 <= length of the array <= 100000
- 0 <= A[i] <= 10^9

---

## Input Format

The first and only argument of input contains an integer array A.

---

## Output Format

Return a single integer denoting the minimum XOR value.

---

## Example Input

### Input 1

A = [0, 2, 5, 7]

### Input 2

A = [0, 4, 7, 9]

---

## Example Output

### Output 1

2

### Output 2

3

---

## Example Explanation

### Explanation 1

0 XOR 2 = 2.

### Explanation 2

4 XOR 7 = 3.

*/

// A < B < C --> Any non-adjacent pair can be replaced by an adjacent pair having a smaller XOR. 
// Therefore, after sorting, checking adjacent pairs is sufficient.

// tc - O(n logn + n) -- O(n logn)
// sc - O(1)

import java.util.*;

public class P18 {
    public int findMinXor(int[] A) {
        Arrays.sort(A);

        int n = A.length;
        int minXor = Integer.MAX_VALUE;

        for (int i = 1; i < n; i++) {
            minXor = Math.min(minXor, A[i] ^ A[i - 1]);
        }

        return minXor;
    }
}