package arrays;

public class P14_StockBuyAndSell {

    private static int optimalBuyAndSellStock(int[] nums){
        int maxProfit = 0;
        int minPrice = nums[0];
        for(int num:nums){
            if(num<minPrice){
                minPrice = num;
            }else{
                int profit = num - minPrice;
                maxProfit = Math.max(profit,maxProfit);
            }
        }

        return maxProfit;
    }
    public static void main(String[] args){
        int[] nums = {7,6,4,3,1};
        int ans = optimalBuyAndSellStock(nums);
        System.out.println(ans);


    }
}
