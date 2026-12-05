package String.FirstUniqueCharacterInString;

// simport java.util.HashMap;

public class Solution {
    public static int firstUniqChar(String s) {
        
        // HashMap<Character, Integer> rslt = new HashMap<>(); //HashMap Approach
        int[] freq = new int[26];                              //Frequency Array Approach
        for (int i = 0; i < s.length(); i++) {
            // rslt.put(s.charAt(i), rslt.getOrDefault(s.charAt(i), 0) + 1);
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            // if (rslt.containsKey(s.charAt(i)) && rslt.get(s.charAt(i)) == 1) {
            //     return i;
            // }

            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "loveleetcode";

        System.out.println(firstUniqChar(s));
    }
}
