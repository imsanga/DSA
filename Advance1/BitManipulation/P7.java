package Advance1.BitManipulation;

/*
# Problem: Find Nth Magic Number

## Problem Description

Given an integer A, find and return the Ath magic number.

A magic number is defined as a number that can be expressed as a power of 5 or a sum of unique powers of 5.

The first few magic numbers are:

5, 25, 30 (5 + 25), 125, 130 (125 + 5), ...

---

## Problem Constraints

- 1 <= A <= 5000

---

## Input Format

The only argument given is an integer A.

---

## Output Format

Return the Ath magic number.

---

## Example Input

### Example Input 1

A = 3

### Example Input 2

A = 10

---

## Example Output

### Example Output 1

30

### Example Output 2

650

---

## Example Explanation

### Explanation 1

Magic numbers in increasing order are [5, 25, 30, 125, 130, ...].

The 3rd element in this sequence is 30.

### Explanation 2

In the sequence shown in Explanation 1, the 10th element is 650.

*/

/*

notes:
1 - 1 - 5^1
2 - 10 - 5^2
3 - 11 - 5^1 + 5^2
4 - 100 - 5^3
5 - 101 - 5^1 + 5^3

*/

// tc - O(log n)
// sc - O(1)

public class P7 {
    public int solve(int A) {
        int ans = 0, power = 5;

        while (A > 0) {
            int temp = A % 2;
            ans += temp * power;
            power *= 5;
            A /= 2;
        }

        return ans;
    }
}