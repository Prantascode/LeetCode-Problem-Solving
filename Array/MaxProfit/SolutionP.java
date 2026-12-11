package Array.MaxProfit;

public class SolutionP {
    public static int maxProfit(int[] prices) {
        
        int profit = 0;
        int minValue = prices[0];
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minValue) {
                minValue = prices[i];
            }

            if (profit < prices[i] - minValue) {
                profit = prices[i] - minValue;
            }
       }
       return profit;
            
    }

    public static void main(String[] args) {
        int[] prices = {2,1,4};
        System.out.println(maxProfit(prices));
    }
}
