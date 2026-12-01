package SlidingWindow.Practice;

public class GetEqualSubstringWithInBuget {
    public static int equalSubstring(String s, String t, int maxCost){

        int[] value = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            value[i] = Math.abs(s.charAt(i) - t.charAt(i));
            System.out.println(value[i]);
        }

        int left = 0;
        int maxLenght = 0;
        int sum = 0;
        for (int right = 0; right < value.length; right++) {
            sum += value[right];

            while (sum > maxCost) {
                sum -= value[left];
                left++;
            }

            maxLenght = Math.max(maxLenght, right - left + 1);
        }
        return maxLenght;

    }
    public static void main(String[] args) {
        String s = "abcd";
        String t = "bcdf";
        int maxCost = 3;

        System.out.println(equalSubstring(s, t, maxCost));
    }
}
