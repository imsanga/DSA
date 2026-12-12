package Advance1.Recursion;

/*
# Problem: Fast Power

## Problem Description

Given two positive integers A and B, implement the Fast Power function to compute A^B.

Note: Please use the approach taught in the class.

---

## Problem Constraints

- A^B would fit in a 64-bit integer type.

---

## Input Format

Two integers A and B.

---

## Output Format

A single integer denoting the answer to A^B.

---

## Example Input

### Input 1

A = 2, B = 10

### Input 2

A = 1, B = 100000000

---

## Example Output

### Output 1

1024

### Output 2

1

---

## Example Explanation

### Explanation 1

2^10 = 2^5 * 2^5

2^5 = 32, so 32 * 32 = 1024.

### Explanation 2

1 raised to any power is 1.

*/

/*
// approach 1:
// tc: O(B) * O(1) => O(B)
// sc: O(B) * O(1) => O(B)

public class Solution {
    public long power(int A, int B) {
        if(A == 1) return 1;

        if(B == 0) {
            return 1;
        }

       return power(A, B - 1) * A;
    }
}

*/

/*

// approach 2:
// tc: O(2^log B) * O(1) => O(B)
// sc: O(log B) * O(1) => O(log B)

public class Solution {
    public long power(int A, int B) {
        if(B == 0) {
            return 1;
        }

       if(B % 2 == 0) {
           return power(A, B / 2) * power(A, B / 2);
       } else {
           return A * power(A, B / 2) * power(A, B / 2);
       }
    }
}
    
*/

// approach 3:
// tc: O(log B) * O(1) => O(log B)
// sc: O(log B) * O(1) => O(log B)

public class P9 {
    public long power(int A, int B) {
        if (B == 0) {
            return 1;
        }

        long p = power(A, B / 2);

        if (B % 2 == 0) {
            return p * p;
        } else {
            return A * p * p;
        }
    }
}