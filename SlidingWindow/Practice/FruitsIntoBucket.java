package SlidingWindow.Practice;

import java.util.HashMap;

public class FruitsIntoBucket {
    public static int totalFruit(int[] fruits) {

        int left = 0;
        int bucket = 2;
        int length = 0;
        int maxLenght = 0;

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int right = 0; right < fruits.length; right++) {
            freq.put(fruits[right], freq.getOrDefault(fruits[right], 0) + 1);

            while (freq.size() > bucket) {
                freq.put(fruits[left], freq.get(fruits[left]) - 1);
                if (freq.get(fruits[left]) == 0) {
                    freq.remove(fruits[left]);
                }
                left++;
            }

            length = right - left + 1;

            maxLenght = Math.max(maxLenght, length);
        }
        return maxLenght;
    }

    public static void main(String[] args) {
        int[] fruits = {1,0,29,29,29,29,29,29,0,0,29,8,8,29,8,29,8,8,15,8,8,15,15,8,15,15,8,8,7,5};
        System.out.println(totalFruit(fruits));
    }
}
