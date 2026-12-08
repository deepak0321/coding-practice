package com.java.problems.arrays;

public class FirstMissingPositive {
    public static void main(String[] args) {
        int[] nums = {3,4,-1,1};
        System.out.println(firstMissingPositive(nums));
    }
    public static int firstMissingPositive(int[] nums) {
        int miss = nums.length;
        for(int i =0 ;i<nums.length;i++){
            if(nums[i] > nums.length || nums[i] <= 0){
                nums[i] = miss + 1;
            }
        }
        for(int i=0;i<nums.length;i++){
            int index = nums[i];
            if(index <= nums.length){
                if(nums[index - 1] > 0)
                    nums[index - 1] = -nums[ index - 1];
            }
        }
        for(int i =0 ;i<nums.length;i++){
            if(nums[i] >= 0){
                return i+1;
            }
        }
        return miss + 1;
    }
}
