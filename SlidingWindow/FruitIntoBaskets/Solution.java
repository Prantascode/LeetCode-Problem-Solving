package SlidingWindow.FruitIntoBaskets;

import java.util.HashMap;

public class Solution {
    public static int totalFruit(int[] fruits) {
        int left = 0;
        int maxLength = 0;
        int length = 0;
        int baskets = 2;
        int right = 0;
        HashMap<Integer,Integer> freq = new HashMap<>();

        while (right < fruits.length) {
            freq.put(fruits[right],freq.getOrDefault(fruits[right], 0) + 1);
            
            while (freq.size() > baskets) {
                freq.put(fruits[left], freq.get(fruits[left]) - 1);
                if (freq.get(fruits[left]) == 0) {
                    freq.remove(fruits[left]);
                }
                left++;
            }
            length = right - left + 1;

            maxLength = Math.max(maxLength,length);
            right++;
        }
        return maxLength;
    }
    public static void main(String[] args) {
        int[] fruits = {1,0,29,29,29,29,29,29,0,0,29,8,8,29,8,29,8,8,15,8,8,15,15,8,15,15,8,8,7,5};
        System.out.println(totalFruit(fruits));
    }
}
