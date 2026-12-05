package String.LongestCommonPrefix;

import java.util.Arrays;

public class Solution {
    public static String longestCommonPrefix(String[] strs) {
        
        Arrays.sort(strs);
        int first = 0;
        int last = strs.length - 1;
        int i = 0;
        while ( i < strs[first].length() && i < strs[last].length()) {

            if (strs[first].charAt(i) == strs[last].charAt(i)) {
                i++;
            }else{
                break;
            }          
        }      
        return strs[first].substring(0, i);
    }

    public static void main(String[] args) {
        String[] strs = {"flower","flow","flight"};

        System.out.println(longestCommonPrefix(strs));
    }
}
