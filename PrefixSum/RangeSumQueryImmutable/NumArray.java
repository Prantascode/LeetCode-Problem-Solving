package PrefixSum.RangeSumQueryImmutable;

public class NumArray {

    private int[] prefixSum;

    public NumArray(int[] nums) {
        int n = nums.length;
        prefixSum = new int[n + 1];
        prefixSum[0] = 0;
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i-1];
        }
        
    }
    
    public int sumRange(int left, int right) {
         
        return prefixSum[right + 1] - prefixSum[left];
    }
    public static void main(String[] args) {
        int[] nums = {-2, 0, 3, -5, 2, -1};

        NumArray numArray = new NumArray(nums);

        int res1 = numArray.sumRange(2, 5);
        System.out.println(res1);
    }
}
