package PrefixSum.FindPrivotIndex;

public class Solution {
    public static int pivotIndex(int[] nums) {
        int total  = 0;
        int leftSum = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }


        for (int i = 0; i < nums.length; i++) {
            int rightSum = total - leftSum - nums[i];
            if (rightSum == leftSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2,1,-1};

        System.out.println(pivotIndex(nums));
    }
}
