class Solution {
    public int majorityElement(int[] nums) {

        int count = 0;
        int ele = 0;

        // Step 1: Find the candidate
        for (int i = 0; i < nums.length; i++) {

            if (count == 0) {//new candidate
                count = 1;
                ele = nums[i];
            }
            else if (nums[i] == ele) {//same candidate
                count++;
            }
            else {//new candidate
                count--;
            }
        }

        // Step 2: Verify the candidate
        int count1 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == ele) {
                count1++;
            }
        }

        if (count1 > nums.length / 2) {
            return ele;
        }

        return -1;
    }
}