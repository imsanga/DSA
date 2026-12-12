package Advance1.Recursion;

/*
# Problem: Last Index Using Recursion

## Problem Description

You are given an array A of size N. Write a recursive function that returns the last index at which an integer B is found in the array.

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

Return the last index of B in the array in integer format if B is present; otherwise, return -1.

---

## Example Input

### Input 1

A = [6, 5, 6, 2]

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

- At index 0, we have 6, which is equal to B, but it is not the last occurrence.
- At index 1, we have 5.
- At index 2, we have 6, which is equal to B and is the last occurrence.

So, the output is 2 and not 0.

### Explanation 2

The element B = 3 is nowhere to be found in the array, so return -1.

*/

// n = A.length
// tc: O(n) * O(1) => O(n)
// sc: O(n) + O(1) => O(n)

public class P14 {
    public int LastIndex(int[] A, int B) {
        return ansIndex(A, B, A.length - 1, A.length);
    }

    public int ansIndex(int[] x, int z, int i, int n) {
        if (x[i] == z) {
            return i;
        } else if (i == 0) {
            return -1;
        }

        return ansIndex(x, z, i - 1, n);
    }
}