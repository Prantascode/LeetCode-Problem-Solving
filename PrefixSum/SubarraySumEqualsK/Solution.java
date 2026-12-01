package PrefixSum.SubarraySumEqualsK;

import java.util.HashMap;

public class Solution {
    public static int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int prefix = 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            if (map.containsKey(prefix-k)) {
                count += map.get(prefix-k);
            }
            map.put(prefix, map.getOrDefault(prefix,0)+1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int k = 3;

        System.out.println(subarraySum(nums, k));

    }
}
