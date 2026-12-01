package Advance1.BitManipulation;

/*
# Problem: Single Number III

## Problem Description

Given an array of positive integers A, two integers appear only once, and all the other integers appear twice.

Find the two integers that appear only once.

Note: Return the two numbers in ascending order.

---

## Problem Constraints

- 2 <= |A| <= 100000
- 1 <= A[i] <= 10^9

---

## Input Format

The first argument is an array of integers of size N.

---

## Output Format

Return an array of two integers that appear only once.

---

## Example Input

### Input 1

A = [1, 2, 3, 1, 2, 4]

### Input 2

A = [1, 2]

---

## Example Output

### Output 1

[3, 4]

### Output 2

[1, 2]

---

## Example Explanation

### Explanation 1

3 and 4 appear only once.

### Explanation 2

1 and 2 appear only once.

*/

// tc - O(n)
// sc - O(1)

import java.util.Arrays;

public class P9 {
    public int[] solve(int[] A) {
        int n = A.length;
        int[] ans = new int[2];

        // xor of all elements
        int xory = 0;
        for (int i = 0; i < n; i++) {
            xory ^= A[i];
        }

        // iterate the xor element and find the first set index
        int xorSetIndex = 0;
        while (xorSetIndex < 32) {
            int m = 1 << xorSetIndex;
            if ((xory & m) != 0) {
                break;
            }
            xorSetIndex++;
        }

        // iterate the array with xorSetIndex and seperate set and unset elements with
        // xor
        int set = 0, unset = 0;
        for (int i = 0; i < n; i++) {
            int m = 1 << xorSetIndex;
            if ((A[i] & m) != 0) {
                set ^= A[i];
            } else {
                unset ^= A[i];
            }
        }

        ans[0] = set;
        ans[1] = unset;
        Arrays.sort(ans);

        return ans;
    }
}
