
/* 1. Find breakpoint.
2. If breakpoint exists, swap.
3. Reverse the remaining suffix (or the entire array if no breakpoint exists).*/
class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int idx = -1;

        // Step 1: Find breakpoint
        for (int i = n - 2; i >= 0; i--) {//from back we start 
            if (nums[i] < nums[i + 1]) {  // Find increasing pair
                idx = i;
                break;                    // Stop after finding breakpoint
            }
        }

        // Step 2: Swap with greater element
        if (idx != -1) {// if 5 4 3 in that case breaking pont is -1 as no breakpont nums[i] always << nums[n+1]
        // so in that case we directly swap the array no need for this step
            for (int i = n - 1; i > idx; i--) {
                if (nums[i] > nums[idx]) {  // Find greater element
                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;
                    break;
                }
            }
        }

        // Step 3: Reverse remaining elements
        int left = idx + 1;
        int right = n - 1;

        while (left < right) {  // Compare indexes
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}