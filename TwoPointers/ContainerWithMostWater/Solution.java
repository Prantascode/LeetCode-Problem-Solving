package TwoPointers.ContainerWithMostWater;

public class Solution {
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxiArea = 0;
        while (left < right) {
            int width = right - left;
            int minheight = Math.min(height[left], height[right]);
            int area = minheight * width;
            maxiArea = Math.max(maxiArea, area);

            if (height[left] < height[right]) {
                left++;
            }else{
                right--;
            }
        }
        return maxiArea;
    }

    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }
}
