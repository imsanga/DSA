package Advance1.BitManipulation;

/*
# Problem: Toggle i-th Bit

## Problem Description

You are given two integers A and B.

- If the B-th bit in A is set, make it unset.
- If the B-th bit in A is unset, make it set.

Return the updated value of A.

---

## Problem Constraints

- 1 <= A <= 10^9
- 0 <= B <= 30

---

## Input Format

The first argument A is an integer.

The second argument B is an integer.

---

## Output Format

Return an integer.

---

## Example Input

### Input 1

A = 4
B = 1

### Input 2

A = 5
B = 2

---

## Example Output

### Output 1

6

### Output 2

1

---

## Example Explanation

### Explanation 1

Given A = 4, which is 100 in binary. The 1st bit is unset, so we make it set.

### Explanation 2

Given A = 5, which is 101 in binary. The 2nd bit is set, so we make it unset.

*/

// tc - O(1)
// sc - O(1)

public class P3 {
    public int solve(int A, int B) {
        return (A ^ (1 << B));
    }
}
