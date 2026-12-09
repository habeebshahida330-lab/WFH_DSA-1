package task_8_d3_wfh;

public class OptimizesStockProfit {
    public static void main(String[] args) {

        int[] arr = {7, 2, 5, 1, 8, 3, 9};

        int minPrice = arr[0];
        int maxProfit = 0;

        int buy = arr[0];
        int sell = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = minPrice;
                sell = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
    }
}
