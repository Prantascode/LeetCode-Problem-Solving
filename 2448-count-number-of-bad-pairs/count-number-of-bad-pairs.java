class Solution {
    public long countBadPairs(int[] nums) {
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
}