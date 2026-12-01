package Advance1.BitManipulation;

/*
# Problem: Unset X Bits from Right

## Problem Description

Given an integer A, unset B bits from the right of A in binary.

For example, if A = 93 and B = 4, the binary representation of A is 1011101.

If we unset the rightmost 4 bits, we get the binary number 1010000, which is equal to the decimal value 80.

---

## Problem Constraints

- 1 <= A <= 10^18
- 1 <= B <= 60

---

## Input Format

The first argument is a single integer A.

The second argument is a single integer B.

---

## Output Format

Return the number with B unset bits from the right.

---

## Example Input

### Input 1

A = 25
B = 3

### Input 2

A = 37
B = 3

---

## Example Output

### Output 1

24

### Output 2

32

---

## Example Explanation

### Explanation 1

A = 11001

After unsetting the rightmost 3 bits:

11000

### Explanation 2

A = 100101

After unsetting the rightmost 3 bits:

100000

*/

// tc - O(n)
// sc - O(1)

public class P8 {
    public long solve(long A, int B) {
        long ans = A;

        for (int i = 0; i < B; i++) {
            int m = 1 << i;

            if ((A & m) != 0) {
                ans ^= m;
            }
        }

        return ans;
    }
}