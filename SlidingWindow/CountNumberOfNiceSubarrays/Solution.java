package SlidingWindow.CountNumberOfNiceSubarrays;

public class Solution {
    public static int numberOfSubarrays(int[] nums, int k) {
        
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    public static int atMost(int[] nums, int k){

        int left = 0;
        int count = 0;
        int niceSubArrayCount = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 != 0) {
                count++;
            }

            while (count > k) {
                if (nums[left] % 2 != 0) {
                    count--;
                }
                left++;
            }

            niceSubArrayCount += right - left + 1;
        }
        return niceSubArrayCount;
    }
    public static void main(String[] args) {
        int[] nums = {2,4,6};
        int k = 1;

        System.out.println(numberOfSubarrays(nums, k));
    }
}
