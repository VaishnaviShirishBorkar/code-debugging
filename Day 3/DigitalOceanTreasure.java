public class DigitalOceanTreasure {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE; // store the lowest price seen so far
        int maxProfit = 0;                // store maximum profit

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];     // update minimum price
            } else if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice; // update maximum profit
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int result = maxProfit(prices);
        System.out.println("Max Profit: " + result);
    }
}
