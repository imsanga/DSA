package Advance1.BitManipulation;

/*
# Problem: Maximum AND Pair

## Problem Description

Given an array A. For every pair of indices i and j (i != j), find the maximum A[i] & A[j].

---

## Problem Constraints

- 1 <= len(A) <= 10^5
- 1 <= A[i] <= 10^9

---

## Input Format

The first argument is an integer array A.

---

## Output Format

Return a single integer that is the maximum A[i] & A[j].

---

## Example Input

### Input 1

A = [53, 39, 88]

### Input 2

A = [38, 44, 84, 12]

---

## Example Output

### Output 1

37

### Output 2

36

---

## Example Explanation

### Explanation 1

53 & 39 = 37

39 & 88 = 0

53 & 88 = 16

The maximum among all these pairs is 37.

### Explanation 2

The maximum bitwise AND among all pairs is (38, 44) = 36.

*/

// tc - O(31 * n) -- O(n)
// sc - O(1)

public class P15 {
    public int solve(int[] A) {
        int n = A.length;
        int ans = 0;

        // since maximum & we iterate from msb
        for (int i = 31; i >= 0; i--) {
            int m = 1 << i;
            int count = 0;

            for (int j = 0; j < n; j++) {
                if ((A[j] & m) != 0) {
                    count++;
                }
            }

            if (count >= 2) {
                for (int k = 0; k < n; k++) {
                    if ((A[k] & m) == 0) {
                        A[k] = 0;
                    }
                }

                ans = ans | m;
            }
        }

        return ans;
    }
}