package PrefixSum.RunningSumOf1DArray;

import java.util.Arrays;

public class Solution {
    public static int[] runningSum(int[] nums) {
        
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i-1];
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1,1,1};

        System.out.println(Arrays.toString(runningSum(nums)));
    }
}
