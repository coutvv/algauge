package com.lomovtsev.alguage.leet.hard;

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
