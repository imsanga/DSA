package Advance1.Recursion;

/*
# Problem: All Indices of Array

## Problem Description

Given an array of integers A with N elements and a target integer B, the task is to find all the indices at which B occurs in the array.

Note: The problem encourages recursive logic for learning purposes. Although the online judge does not enforce recursion, it is recommended to use recursive solutions to align with the question's spirit.

---

## Problem Constraints

- 1 <= N <= 10^3
- 1 <= A[i] <= 10^3
- 1 <= B <= 10^3
- It is guaranteed that the target B exists at least once in the array A.

---

## Input Format

- The first argument is an array of integers A.
- The second argument is the target integer B.

---

## Output Format

Return the sorted array of indices.

---

## Example Input

### Input 1

A = [1, 2, 3, 4, 5]

B = 1

### Input 2

A = [8, 9, 5, 6, 5, 5]

B = 5

---

## Example Output

### Output 1

[0]

### Output 2

[2, 4, 5]

---

## Example Explanation

### Explanation 1

The target 1 occurs at index 0, so return [0].

### Explanation 2

The target 5 occurs at indices [2, 4, 5].

*/

// n = A.length
// tc: O(n) * O(1) => O(n)
// sc: O(n) * O(1) => O(n)

import java.util.*;

public class P7 {
    ArrayList<Integer> temp = new ArrayList<>();

    public ArrayList<Integer> allIndices(ArrayList<Integer> A, int B) {
        ans(A, B, 0);
        return temp;
    }

    public void ans(ArrayList<Integer> A, int B, int i) {
        if (A.get(i) == B) {
            temp.add(i);
        }

        if (i == A.size() - 1) {
            return;
        }

        ans(A, B, i + 1);
    }
}