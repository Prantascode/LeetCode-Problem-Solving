package HashMap.TwoSum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> store = new HashMap<>();

        int[] ans = new int[2];

        for (int i = 0; i < nums.length; i++) {
            if (store.containsKey(target - nums[i])) {
                ans[0] = store.get(target-nums[i]);
                ans[1] = i;
                break;
            }

            store.put(nums[i], i);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    }
}
