package Advance1.Recursion;

/*
# Problem: First Index Using Recursion

## Problem Description

You are given an array A of size N. Write a recursive function that returns the first index at which an integer B is found in the array.

NOTE: If B is not found anywhere in the array, return -1.

---

## Problem Constraints

- 1 <= N <= 100
- -1000 <= A[i] <= 1000
- -1000 <= B <= 1000

---

## Input Format

The function contains two arguments:
- The first argument is the array A.
- The second argument is the element B that is to be searched.

---

## Output Format

Return the index of B in integer format if B is present in the array; otherwise, return -1.

---

## Example Input

### Input 1

A = [-3, 5, 6, 2]

B = 6

### Input 2

A = [0, 1, 0, 2]

B = 3

---

## Example Output

### Output 1

2

### Output 2

-1

---

## Example Explanation

### Explanation 1

- At index 0, we have -3.
- At index 1, we have 5.
- At index 2, we have 6, which is equal to B.

### Explanation 2

The element B = 3 is nowhere to be found in the array, so return -1.

*/

// n = A.length
// tc: O(n) * O(1) => O(n)
// sc: O(n) + O(1) => O(n)

public class P13 {
    public int FirstIndex(int[] A, int B) {
        return ansIndex(A, B, 0, A.length);
    }

    public int ansIndex(int[] x, int z, int i, int n) {
        if (x[i] == z) {
            return i;
        } else if (i == n - 1) {
            return -1;
        }

        return ansIndex(x, z, i + 1, n);
    }
}