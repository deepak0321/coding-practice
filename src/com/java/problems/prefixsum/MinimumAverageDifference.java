package com.java.problems.prefixsum;

public class MinimumAverageDifference {
    public static void main(String[] args) {
        int[] nums = {2,5,3,9,5,3};
        System.out.println("Minimum Average = " + minimumAverageDifference(nums));
    }

    public static int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for(int num: nums){
            totalSum += num;
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = nums.length;
        for(int i = 0; i < nums.length; i++ ){
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            long leftAvg = leftSum / (i+1);
            long rightAvg =  (i == nums.length -1) ? 0 : rightSum / (nums.length - i - 1);
            long avg = Math.abs(leftAvg - rightAvg );
            if( avg < minDiff) {
                minDiff = avg;
                minIndex = i;
            }
        }
        return minIndex;
    }
}
