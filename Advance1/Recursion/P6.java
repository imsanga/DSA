package Advance1.Recursion;

/*
# Problem: Decreasing Increasing in One Function

## Problem Description

Print N numbers in Decreasing Order and then in Increasing Order.

1. You are given a positive number N.
2. You are required to print the numbers from N to 1.
3. You are required to not use any loops.
4. Don't change the signature of the function DecThenInc.

NOTE: Please print a new line after printing the output.

---

## Problem Constraints

- 1 <= N <= 100

---

## Input Format

The first line contains a single integer N.

---

## Output Format

A single line having numbers printed from N to 1 and then from 1 to N.

---

## Example Input

### Input 1

4

### Input 2

1

---

## Example Output

### Output 1

4 3 2 1 1 2 3 4

### Output 2

1 1

*/

// tc: O(A+A) * O(1) => O(A)
// sc: O(A+A) + O(1) => O(A)

public class P6 {
    public void DecThenInc(int A) {
        printDec(A);
        printAsc(A);
        System.out.println();
    }

    public void printDec(int x) {
        if (x == 0) {
            return;
        }

        System.out.print(x + " ");
        printDec(x - 1);
    }

    public void printAsc(int y) {
        if (y == 0) {
            return;
        }

        printAsc(y - 1);
        System.out.print(y + " ");
    }
}
