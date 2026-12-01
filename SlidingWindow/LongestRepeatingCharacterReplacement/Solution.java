package SlidingWindow.LongestRepeatingCharacterReplacement;

public class Solution {
    public static int characterReplacement(String s, int k) {
        int left = 0;
        int maxLength = 0;
        int maxFreq = 0;

        //HashMap approach

        // HashMap<Character, Integer> freq = new HashMap<>();
        // for (int right = 0; right < s.length(); right++) {

        //     freq.put(s.charAt(right), freq.getOrDefault(s.charAt(right),0) + 1);
            
        //     maxFreq = Math.max(maxFreq, freq.get(s.charAt(right)));

        //     while ((right - left + 1) - maxFreq > k) {

        //         freq.put(s.charAt(left), freq.get(s.charAt(left)) - 1);

        //         if (freq.get(s.charAt(left)) == 0) {
        //             freq.remove(s.charAt(left));
        //         }
        //         left++;
        //     }

        //Frequrnce array 

        int[] freq = new int[26];

        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';

            freq[index]++;

            maxFreq = Math.max(maxFreq, freq[index]);

            while ((right - left + 1) - maxFreq > k ) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "AABABBA";
        System.out.println(characterReplacement(s, 1));
    }
}
