package Advance1.BitManipulation;

/*
# Problem: Finding Good Days

## Problem Description

Alex has a cat named Boomer. He decides to put his cat to the test for eternity.

He starts on day 1 with one stash of food unit. Every next day, the stash doubles.

If Boomer is well behaved during a particular day, only then does she receive food worth equal to the stash produced on that day.

Boomer receives a net worth of A units of food. What is the number of days she received the stash?

---

## Problem Constraints

- 1 <= A <= 2^31 - 1

---

## Input Format

The first and only argument is an integer A.

---

## Output Format

Return an integer denoting the number of days Boomer was well behaved.

---

## Example Input

### Input 1

A = 5

### Input 2

A = 8

---

## Example Output

### Output 1

2

### Output 2

1

---

## Example Explanation

### Explanation 1

To eat a total of 5 units of food, Boomer behaved normally on Day 1 and on Day 3.

### Explanation 2

To eat a total of 8 units of food, Boomer behaved normally only on Day 4.

*/

// count no of 1's

// tc - O(log n)
// sc - O(1)

public class P11 {
    public int solve(int A) {
        int count = 0;

        while (A > 0) {
            if ((A & 1) == 1) {
                count++;
            }
            A = A >> 1;
        }

        return count;
    }
}