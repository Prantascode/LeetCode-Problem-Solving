package SlidingWindow.GetEqualSubstringsWithinBudget;


public class Solution {
    public static int equalSubstring(String s, String t, int maxCost) {

        int[] arr = new int[s.length()];

        for (int i = 0; i < s.length(); i++) {
            arr[i] = Math.abs(s.charAt(i) - t.charAt(i));
            //System.out.println(arr[i]);
        }
        

        int left = 0; int right = 0;
        int maxLenth = 0;
        int sum = 0;
        while(right < arr.length) {
            sum += arr[right];
            //System.out.println(sum);

            while (sum > maxCost) {
                sum -= arr[left];
                left++;  
            }

            maxLenth = Math.max(maxLenth,  right - left + 1);
            right++;
        }
        return maxLenth;
    }
    public static void main(String[] args) {
        String s = "abcd";
        String t = "bcdf";
        int maxCost = 3;
        System.out.println(equalSubstring(s, t, maxCost));
    }
}
