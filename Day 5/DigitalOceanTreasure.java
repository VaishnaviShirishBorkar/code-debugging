/*
 Question 2: Best Time to Buy and Sell Coin - Digital Ocean

 Theme: Digital Ocean / Cyberworld

 You are trading digital coins in a cyber ocean. Each day's coin value is given in an array "prices".
 You are allowed to buy once and sell once. Your goal is to maximize profit to gain access
 to the treasure of the digital sea.

 Input: prices = [7, 1, 5, 3, 6, 4]
 Output: 5

 Explanation:
 Buy at price 1 (day 2), sell at price 6 (day 5), profit = 6 - 1 = 5.

 Constraints:
 - You must buy before you sell.
 - Only one transaction is allowed.
*/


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
