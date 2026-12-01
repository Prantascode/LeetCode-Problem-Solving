package SlidingWindow.NumberofSubstringsContainingAllThreeCharacters;

public class Solution {
    public static int numberOfSubstrings(String s) {
        int left = 0;
        int length = s.length();
        int total = 0;

        int[] freq = new int[3];

        for (int right = 0;right < length;right++) {

            freq[s.charAt(right) - 'a']++;

            while (freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {
                
                total += length - right;

                freq[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        String s = "abcabc";
        System.out.println(numberOfSubstrings(s));
    }
}
