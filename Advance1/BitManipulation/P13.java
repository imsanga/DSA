package Advance1.BitManipulation;

/*
# Problem: Count Subarrays With Bitwise OR Equal to Zero

## Problem Description

Given an array consisting of 0s and 1s, find the count of subarrays for which the bitwise OR of all elements in the subarray is 0.

*/

// tc - O(n)
// sc - O(1)

public class P13 {
    public static void main(String[] args) {
        int[] A = { 1, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0 };
        int n = A.length;

        int count = 0, ans = 0;

        for (int i = 0; i < n; i++) {
            if (A[i] == 0) {
                count++;
            } else if (count > 0) {
                ans += (count * (count + 1)) / 2;
                count = 0;
            }
        }

        if (count > 0) {
            ans += (count * (count + 1)) / 2;
        }

        System.out.println("Total Bitwise OR subarrays with 0 : " + ans);
    }
}