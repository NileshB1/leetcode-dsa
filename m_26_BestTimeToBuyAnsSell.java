package dsa.interview.mc;

public class BestTimeToBuyAnsSell {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int profit = getMaxProfit(prices);
        System.out.println("Max profit is: " + profit);
    }

    public static int getMaxProfit(int[] prices) {
        int profit = 0;
        for(int i=1; i < prices.length; i++) {
            if(prices[i] > prices[i-1]) {
                profit += prices[i] - prices[i-1];
            }
        }
        return profit;
    } //TC: O(n), SC: O(1)
}
