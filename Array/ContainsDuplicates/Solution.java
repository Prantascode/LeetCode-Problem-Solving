package Array.ContainsDuplicates;

import java.util.Arrays;

public class Solution {
     public static  boolean containsDuplicate(int[] nums) {
        
        Arrays.sort(nums);
        
        int i = 0;
        int j = i+1;
        while (i<=nums.length - 1) {
            if (nums[i] == nums[j]) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,2,3};
        System.out.println(containsDuplicate(nums));
    }
}
