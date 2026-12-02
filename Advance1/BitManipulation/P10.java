package Advance1.BitManipulation;

/*
# Problem: Number of 1 Bits

## Problem Description

Write a function that takes an integer and returns the number of 1 bits present in its binary representation.

---

## Problem Constraints

- 1 <= A <= 10^9

---

## Input Format

The first and only argument contains an integer A.

---

## Output Format

Return an integer.

---

## Example Input

### Input 1

11

### Input 2

6

---

## Example Output

### Output 1

3

### Output 2

2

---

## Example Explanation

### Explanation 1

11 is represented as 1011 in binary.

### Explanation 2

6 is represented as 110 in binary.

*/

// tc - O(log n)
// sc - O(1)

public class P10 {
    public int numSetBits(int A) {
        int count = 0;

        // left shift
        // for(int i = 0; i < 32; i++) {
        // int m = 1 << i;

        // if((A & m) != 0) {
        // count++;
        // }
        // }

        // normal
        // while (A > 0) {
        // if(A % 2 != 0) count++;
        // A /= 2;
        // }

        // right shift
        while (A > 0) {
            if ((A & 1) == 1) {
                count++;
            }

            A = A >> 1;
        }

        return count;
    }
}