package Array.FourSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
       
        
        for (int i = 0; i < nums.length - 3; i++) {
            if (i>0 && nums[i] == nums[i-1]) {
                continue;
            }
            for (int j = i+1; j < nums.length - 2; j++) {
                if (j > i+1 && nums[j] == nums[j-1]) {
                    continue;
                }
                int k = j+1;
                int q = nums.length - 1;
                while (k < q) {
                    long total = (long)nums[i]+nums[j]+nums[k]+nums[q];
                    // System.out.println(nums[i]+" "+nums[j]+" "+nums[k]+" "+nums[q] + " " + total);
                    if (total < target) {
                        k++;
                    }else if (total > target) {
                        q--;
                    }else{
                        res.add(Arrays.asList( nums[i],nums[j],nums[k],nums[q]));
                        k++;
                        q--;
                        while (k < q && nums[k] == nums[k-1]) {
                            k++;
                        }

                        while (k < q && nums[q] == nums[q+1]) {
                            q--;
                        }
                    }
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {-3,-2,-1,0,0,1,2,3};
        int target = 0;

        System.out.println(fourSum(nums, target));
    }
}
