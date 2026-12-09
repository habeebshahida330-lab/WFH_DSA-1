package task_8_d3_wfh;

public class StockProfit {
    public static void main(String[] args) {

        int[] arr = {7, 2, 5, 1, 8, 3, 9};

        int maxProfit = 0;
        int buy = 0, sell = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                int profit = arr[j] - arr[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buy = arr[i];
                    sell = arr[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
    }
}
