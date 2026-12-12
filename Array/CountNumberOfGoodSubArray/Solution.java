package Array.CountNumberOfGoodSubArray;

public class Solution {
    public static int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    public static int atMost(int[] nums, int k){
        int count = 0;
        int numberOfSubarrays = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 != 0) {
                count++;
            }

            while (count > k) {
                if (nums[right] % 2 != 0) {
                    count--;
                }
                left++;
            }
            numberOfSubarrays += right - left + 1;
        }

        return numberOfSubarrays;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,2,1,1};
        int k = 3;
        System.out.println(numberOfSubarrays(nums, k));
    }
    
}
