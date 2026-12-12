package Advance1.Recursion;

/*
# Problem: Max of an Array Using Recursion

## Problem Description

Given an array A of size N, write a recursive function that returns the maximum element of the array.

---

## Problem Constraints

- 1 <= N <= 100
- -1000 <= A[i] <= 1000

---

## Input Format

The first line contains the array A.

---

## Output Format

A single integer representing the maximum value of the array.

---

## Example Input

### Input 1

A = [12, 10, 3, 4, 5]

### Input 2

A = [1, -5, 80, -40]

---

## Example Output

### Output 1

12

### Output 2

80

---

## Example Explanation

### Explanation 1

The maximum element of the array A = [12, 10, 3, 4, 5] is 12.

### Explanation 2

The maximum element of the array A = [1, -5, 80, -40] is 80.

*/

// n = A.length
// tc: O(n) * O(1) => O(n)
// sc: O(n) + O(1) => O(n)

public class P12 {
    public int getMax(int[] A) {
        return maxOfArr(A, 0, A.length);
    }

    public int maxOfArr(int[] x, int i, int n) {
        if (i == n - 1) {
            return x[n - 1];
        }

        return Math.max(maxOfArr(x, i + 1, n), x[i]);
    }
}