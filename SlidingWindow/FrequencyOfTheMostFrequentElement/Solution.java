package SlidingWindow.FrequencyOfTheMostFrequentElement;

import java.util.Arrays;

public class Solution {
    public static int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        
        long windowSum  = 0;
        int left = 0;
        int ans = 0;

        for (int right = 0; right < nums.length; right++) {

            windowSum += nums[right];

            while ((long) (right - left + 1) * nums[right] - windowSum > k) {
                windowSum -= nums[left];
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }
       
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1,1,5,6,7,7};
        int k = 9;
        System.out.println(maxFrequency(nums, k));
    }
}
