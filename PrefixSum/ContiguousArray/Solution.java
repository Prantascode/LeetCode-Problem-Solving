package PrefixSum.ContiguousArray;

import java.util.HashMap;

public class Solution {
    public static int findMaxLength(int[] nums) {
        int n = nums.length;
        int prefix = 0;
        int maxLength = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        for (int i = 0; i < n; i++) {
            prefix += (nums[i] == 1) ? 1 : -1;

            if (map.containsKey(prefix)) {
                int length = i - map.get(prefix);
                maxLength = Math.max(maxLength, length);
            }
            else{
                map.put(prefix, i);
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,1,1,1,1,0,0,0};
        System.out.println(findMaxLength(nums));
    }
}
