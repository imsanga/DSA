package Advance1.oneDarray;

/*
# Problem: Add One To Number

## Problem Description

Given a non-negative number represented as an array of digits, add 1 to the number (increment the number represented by the digits).

The digits are stored such that the most significant digit is at the head of the list.

NOTE: Certain things are intentionally left unclear in this question, which you should practice asking the interviewer.

For example, the following are some good questions to ask:

Q: Can the input have 0's before the most significant digit? Or, in other words, is 0 1 2 3 a valid input?

A: For the purpose of this question, YES.

Q: Can the output have 0's before the most significant digit? Or, in other words, is 0 1 2 4 a valid output?

A: For the purpose of this question, NO. Even if the input has zeroes before the most significant digit.

---

## Problem Constraints

- 1 <= size of the array <= 1000000

---

## Input Format

The first argument is an array of digits.

---

## Output Format

Return the array of digits after adding one.

---

## Example Input

### Input 1

[1, 2, 3]

---

## Example Output

### Output 1

[1, 2, 4]

---

## Example Explanation

### Explanation 1

Given vector is [1, 2, 3].

The returned vector should be [1, 2, 4] as 123 + 1 = 124.

*/

// tc: O(n)
// sc: O(n)

import java.util.*;

public class P7 {
    public ArrayList<Integer> plusOne(ArrayList<Integer> A) {
        int n = A.size();

        // remove leading zeros
        int zeros = 0;
        for (int i = 0; i < n; i++) {
            if (A.get(i) == 0)
                zeros++;
            else
                break;
        }

        // if all are zeros in ArrayList
        if (zeros == n)
            return new ArrayList<>(Arrays.asList(1));

        // arraylist constructed after removal of zeros
        ArrayList<Integer> ans = new ArrayList<>(A.subList(zeros, n));
        int x = ans.size();

        // iterate arrayList, add 1 and return
        for (int i = x - 1; i >= 0; i--) {
            if (ans.get(i) < 9) {
                ans.set(i, ans.get(i) + 1);
                return ans;
            }

            ans.set(i, 0);
        }

        // if all digits are 9
        ans.add(0, 1);

        return ans;
    }
}
