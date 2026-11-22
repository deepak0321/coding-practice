package com.java.problems;

import java.util.Arrays;

public class LHS {
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,2,3,4,5,1,1,1,1};
        System.out.println(findLHS(nums));
    }

    public static int findLHS(int[] nums) {
        Arrays.sort(nums);
        int left = 0;
        int right = 0;
        int count = 0;
        while (right < nums.length) {
           int min = nums[left];
            int max = nums[right];
            if (max - min == 1) {
                count = right - left + 1;
                right++;
            } else if (max - min > 1) {
                left++;
            } else right++;


        }
        return count;
    }
}
