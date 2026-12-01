package SlidingWindow.Practice;

import java.util.ArrayList;
import java.util.List;

public class FindAllAnagramsInAString {
    public static List<Integer> findAnagrams(String s, String p){

        int[] sCount = new int[26];
        int[] pCount = new int[26];

        for (int i = 0; i < p.length(); i++) {
            sCount[s.charAt(i) - 'a']++;
            pCount[p.charAt(i) - 'a']++;
        }

        List<Integer> res = new ArrayList<>();

        for (int i = 0; i <= s.length() - p.length(); i++) {
            if (isEqual(sCount, pCount)) res.add(i);

            if (i + p.length() < s.length()) {
                sCount[s.charAt(i) - 'a']--;
                sCount[s.charAt(i+p.length()) - 'a']++;
            }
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
