package Array.SwapTwoValue;

import java.util.Arrays;

public class solu {
    public static int[] swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        return new int[]{a,b};
    }

    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        System.out.println(Arrays.toString(swap(a, b)));
    }
}
