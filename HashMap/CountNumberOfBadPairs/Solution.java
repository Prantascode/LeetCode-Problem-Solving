package HashMap.CountNumberOfBadPairs;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static long countBadPairs(int[] nums) {
        long goodPair = 0;
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i] - i, map.getOrDefault(nums[i] - i, 0) + 1);
        }
       for (int val : map.values()) {
            if (val > 1) {
                goodPair += (long)val*(val-1)/2;
            }
       }
       return (long)n*(n-1)/2 - goodPair;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};

        System.out.println(countBadPairs(nums));
    }
}
