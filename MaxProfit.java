public class MaxProfit {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

        int minPrice = prices[0];
        int currProfit = 0;
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {

            minPrice = Math.min(minPrice, prices[i]);

            currProfit = prices[i] - minPrice;

            maxProfit = Math.max(maxProfit, currProfit);
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);
    }
}