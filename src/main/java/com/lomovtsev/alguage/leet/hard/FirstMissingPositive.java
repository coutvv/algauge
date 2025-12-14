package com.lomovtsev.alguage.leet.hard;

/**
 * Given an unsorted integer array, find the first missing positive integer. 
 * For example, Given [1,2,0] return 3, and [3,4,-1,1] return 2.
 * Your algorithm should run in O(n) time and uses constant space.
 * <p/>
 * <a href="https://leetcode.com/problems/first-missing-positive/description/">task</a>
 */
public class FirstMissingPositive {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int value = nums[i];
            while (value > 0 && value <= n && nums[value - 1] != value) {
                int temp = nums[value - 1];
                nums[value - 1] = value;
                nums[i] = temp;
                value = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
