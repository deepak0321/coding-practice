package com.java.problems.arrays;

import java.util.*;

public class FindMissingNumbers {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,5};
        System.out.println(findDisappearedNumbers(nums));
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int temp = nums[i] < 0 ? - nums[i] : nums[i] ;
            nums[temp - 1] = nums[temp - 1] < 0 ? nums[temp - 1] : -nums[temp - 1] ;
        }
        for (int i = 0;i < nums.length;i++) {
            if (nums[i] > 0) {
                list.add(i+1);
            }
        }
        return list;
    }
}

