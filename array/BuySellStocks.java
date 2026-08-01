package array;

import java.util.*;

public class BuySellStocks {
    public static int buysellstock(int prices[]) {
        int maxprofit = 0;
        int buyPrice = Integer.MAX_VALUE;

        // 1 for loop to track 2 cases:-

        for (int i = 0; i < prices.length; i++) {

            // case 1:-
            if (buyPrice < prices[i]) { // prices[i] is selling price ie, current price

                int profit = prices[i] - buyPrice;// current profit

                maxprofit = Math.max(profit, maxprofit);

            } else { // buyprice > prices[i](selling price/ current price ), update buyprice as
                     // selling price
                buyPrice = prices[i];

            }

        }
        return maxprofit;
    }

    public static void main(String[] args) {
        int prices[] = { 7, 1, 5, 3, 6, 4 };
        // System.out.println(buysellstock(prices));
        int result = buysellstock(prices);
        System.out.println("MAX PROFIT IS " + result);
    }

}
