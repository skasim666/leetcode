class Solution {
    public int maxProfit(int[] nums) {

        int n = nums.length;

        int minprice = nums[0];  // Minimum buying price
        int maxprofit = 0;       // Maximum profit

        for (int i = 0; i < n; i++) {

            minprice = Math.min(minprice, nums[i]); // Hint: Update minimum buying price

            int profit = nums[i] - minprice; // Hint: Profit if sold today

            maxprofit = Math.max(maxprofit, profit); // Hint: Update maximum profit

        }

        return maxprofit;
    }
}