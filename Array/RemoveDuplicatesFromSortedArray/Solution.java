package Array.RemoveDuplicatesFromSortedArray;

public class Solution {
    public static int removeDuplicates(int[] nums){

        int j = 1;
        for (int i = 1; i < nums.length; i++) { // Time Complexity: O(n)
            if (nums[i] != nums[j-1]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
    public static void main(String[] args) {
        int[] num = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(num));
        
    }
}
