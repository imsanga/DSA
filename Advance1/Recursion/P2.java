package Advance1.Recursion;

/*
# Problem: Print 1 to A Function

## Problem Description

You are given an integer A. Print numbers from 1 to A using recursion.

NOTE: After printing all the numbers from 1 to A, print a new line.

---

## Problem Constraints

- 1 <= A <= 10^4

---

## Input Format

The first argument A is an integer.

---

## Output Format

Print A space-separated integers from 1 to A.

NOTE:
- There should be exactly one space after each integer.
- After printing all the integers, print a new line.

---

## Example Input

### Input 1

A = 10

### Input 2

A = 5

---

## Example Output

### Output 1

1 2 3 4 5 6 7 8 9 10 

### Output 2

1 2 3 4 5 

---

## Example Explanation

### Explanation 1

Print integers from 1 to 10, separated by spaces.

### Explanation 2

Print integers from 1 to 5, separated by spaces.

*/

// tc: O(A) * O(1) => O(A)
// sc: O(A) + O(1) => O(A)

public class P2 {
    public void solve(int A) {
        print1ToA(A);
        System.out.println();
    }

    public void print1ToA(int x) {

        if (x == 0) {
            return;
        }

        print1ToA(x - 1);
        System.out.print(x + " ");
    }
}