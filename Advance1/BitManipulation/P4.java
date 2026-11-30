package Advance1.BitManipulation;

/*
# Problem: Unset i-th Bit

## Problem Description

You are given two integers A and B.

- If the B-th bit in A is set, make it unset.
- If the B-th bit in A is unset, leave it as it is.

Return the updated value of A.

NOTE:

The bit position is 0-indexed, which means that the least significant bit (LSB) has index 0.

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

4

### Output 2

1

---

## Example Explanation

### Explanation 1

Given A = 4, which is 100 in binary. The 1st bit is already unset.

### Explanation 2

Given A = 5, which is 101 in binary. We unset the 2nd bit.

It becomes 001, which is 1 in decimal.

*/

// tc - O(1)
// sc - O(1)

public class P4 {
    public int solve(int A, int B) {
        int m = 1 << B;

        if ((A & m) != 0) {
            return A ^ m;
        } else {
            return A;
        }
    }
}
