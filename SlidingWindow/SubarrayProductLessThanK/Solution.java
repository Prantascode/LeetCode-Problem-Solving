package SlidingWindow.SubarrayProductLessThanK;

public class Solution {
    public static int numSubarrayProductLessThanK(int[] nums, int k) {

        if (k == 0) {
            return 0;
        }
        int n = nums.length;
        int left = 0;
        int multiply = 1;
        int total = 0;
        for (int right = 0; right < n; right++) {
            multiply *= nums[right];
    
            while (multiply >= k) {
                multiply /= nums[left];
                left++;
            }
            if (multiply < k) {
                total += (right - left + 1);
            }
        }
        return total;
    }
    public static void main(String[] args) {
        int[] nums = {10,5,2,6};
        int k = 0;
        System.out.println(numSubarrayProductLessThanK(nums, k));
    }
}
