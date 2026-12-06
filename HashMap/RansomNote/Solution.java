package HashMap.RansomNote;

//import java.util.HashMap;

public class Solution {
    public static boolean canConstruct(String ransomNote, String magazine) {

        // HashMap<Character, Integer> map = new HashMap<>(); HashMap Approach
        // HashMap<Character, Integer> map1 = new HashMap<>();

        // for (int i = 0; i < ransomNote.length(); i++) {
        //     map.put(ransomNote.charAt(i), map.getOrDefault(ransomNote.charAt(i), 0)+1);
        // }
        // System.out.println(map);

        // for (int i = 0; i < magazine.length(); i++) {
        //     map1.put(magazine.charAt(i), map1.getOrDefault(magazine.charAt(i), 0)+1);
        // }
        // System.out.println(map1);

        // for (char ch : map.keySet()) {
        //     if (!map1.containsKey(ch) || map1.get(ch) < map.get(ch)) {
        //         return false;
        //     }
        // }
        
        // return true;

        int[] count = new int[26];

        for (int i = 0; i < magazine.length(); i++) {
            int index =  magazine.charAt(i) - 'a';
            count[index]++;
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            int index = ransomNote.charAt(i) - 'a';
            count[index]--;

            if (count[index] < 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String ransomNote = "bg";
        String magazine = "efjbdfbdgfjhhaiigfhbaejahgfbbgbjagbddfgdiaigdadhcfcj";

        System.out.println(canConstruct(ransomNote, magazine));
    }
}
