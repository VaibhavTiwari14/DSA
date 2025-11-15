package Arrays;

// buy at minimum and sell at maximum

public class BestTimeToBuyAndSellStocks {
    public static int find(int[] prices){
        int start = prices[0], maxProfit = 0;
        for(int price : prices){
            start = Math.min(start,price);
            maxProfit = Math.max(maxProfit, price-start);
        }
        return maxProfit;
    }
}
