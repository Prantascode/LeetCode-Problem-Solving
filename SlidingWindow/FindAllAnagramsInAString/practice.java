package SlidingWindow.FindAllAnagramsInAString;

import java.util.ArrayList;
import java.util.List;

public class practice {
    public static List<Integer> findAnagrams(String s, String p) {
        
        ArrayList<Integer> res = new ArrayList<>();
    
        if (p.length() > s.length()) {
            return res;
        }

        int[] sCount = new int[26];
        int[] pCount = new int[26];

        for (int i = 0; i < p.length(); i++) {
            sCount[s.charAt(i) - 'a']++;
            pCount[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length() - p.length(); i++) {
            if (isEqual(sCount, pCount)) {
                res.add(i);
            }

            sCount[s.charAt(i + p.length()) - 'a']++;
            sCount[s.charAt(i) - 'a']--;
        }
        return res;
    }

    public static boolean isEqual(int[] arr1, int[] arr2){
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(findAnagrams(s, p));
    }

}
