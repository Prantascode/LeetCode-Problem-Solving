package HashMap.SortCharactersByFrequency;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution {
    public static String frequencySort(String s ){

        HashMap<Character,Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }

        List<Character> chars = new ArrayList<>(map.keySet());
        chars.sort((a,b) -> map.get(b) - map.get(a));

        StringBuilder result = new StringBuilder();

        for (char ch : chars) {
            int frequency  = map.get(ch);

            for (int i = 0; i < frequency; i++) {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String s = "tree";

        System.out.println(frequencySort(s));
    }
}
