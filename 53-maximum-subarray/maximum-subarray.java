class Solution {
    public int maxSubArray(int[] nums) {

        int n = nums.length;
        int sum = 0;
        int maxsum = Integer.MIN_VALUE;

        int start = 0;       // Current subarray starting index
        int ansStart = 0;    // Final subarray starting index
        int ansEnd = 0;      // Final subarray ending index

        for (int i = 0; i < n; i++) {

            if (sum == 0) {
                start = i;   // Hint: Mark new starting index
            }

            sum += nums[i];

            if (maxsum < sum) {
                maxsum = sum;

                ansStart = start; // Hint: Store best starting index
                ansEnd = i;       // Hint: Store best ending index
            }

            if (sum < 0) {
                sum = 0;
            }
        }

        // Print maximum subarray
        for (int i = ansStart; i <= ansEnd; i++) {
            System.out.print(nums[i] + " "); // Hint: Print elements between saved indices
        }

        System.out.println();

        return maxsum;
    }
}