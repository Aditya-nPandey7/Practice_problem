public class ProfitLoss {
    public static void main(String[] args) {
        double costPrice = 129.0;
        double sellingPrice = 191.0;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        // Using a single print statement with \n for a new line
        System.out.println("The Cost Price is INR " + costPrice + 
                           " and Selling Price is INR " + sellingPrice + 
                           "\nThe Profit is INR " + profit + 
                           " and the Profit Percentage is " + profitPercentage + "%");
    }
}