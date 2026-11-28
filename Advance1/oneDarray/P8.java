package Advance1.oneDarray;

/*
# Problem: Next Permutation

## Problem Description

Implement the next permutation, which rearranges numbers into the numerically next greater permutation of numbers for a given array A of size N.

If such an arrangement is not possible, it must be rearranged as the lowest possible order, i.e., sorted in ascending order.

NOTE:

- The replacement must be in-place; do not allocate extra memory.
- DO NOT USE LIBRARY FUNCTION FOR NEXT PERMUTATION. Use of library functions will disqualify your submission retroactively and will give you penalty points.

---

## Problem Constraints

- 1 <= N <= 5 * 10^5
- 1 <= A[i] <= 10^9

---

## Input Format

The first and only argument of input has an array of integers A.

---

## Output Format

Return an array of integers representing the next permutation of the given array.

---

## Example Input

### Input 1

A = [1, 2, 3]

### Input 2

A = [3, 2, 1]

---

## Example Output

### Output 1

[1, 3, 2]

### Output 2

[1, 2, 3]

---

## Example Explanation

### Explanation 1

The next permutation of [1, 2, 3] will be [1, 3, 2].

### Explanation 2

No arrangement is possible such that the numbers are arranged into the numerically next greater permutation.

So, the array is rearranged into the lowest possible order.

*/

// tc: O(n)
// sc: O(1)

public class P8 {

    public void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public int[] nextPermutation(int[] A) {
        int n = A.length;

        // find the pivot index
        int pivot = n - 2;
        for (int i = n - 2; i >= 0; i--) {
            if (A[i] >= A[i + 1]) {
                pivot--;
            } else {
                break;
            }
        }

        // if all elements are in descending order
        if (pivot == -1) {
            reverse(A, 0, n - 1);
            return A;
        }

        // swap pivoted index element with element greater to right of it
        for (int i = n - 1; i > pivot; i--) {
            if (A[i] > A[pivot]) {
                int temp = A[i];
                A[i] = A[pivot];
                A[pivot] = temp;
                break;
            }
        }

        // reverse after pivoted index
        reverse(A, pivot + 1, n - 1);

        return A;
    }
}
