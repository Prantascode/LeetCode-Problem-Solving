package SlidingWindow.MinimumSizeSubarraySum;

public class Solution {
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int sum = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                sum = sum - nums[left];
                left++;
                
            }
            
        }
        if (minLength == Integer.MAX_VALUE) {
            return 0;
        }
        
        return minLength;
    }

    public static void main(String[] args) {
        int target = 15;
        int[] nums = {5,1,3,5,10,7,4,9,2,8};

        System.out.println(minSubArrayLen(target, nums));
    }
}
