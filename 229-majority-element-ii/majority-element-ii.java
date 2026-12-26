

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;                  // Store array length
        ArrayList<Integer> ans = new ArrayList<>(); // Store final answer

        int ele1 = 0;                          // First candidate
        int ele2 = 0;                          // Second candidate
        int count1 = 0;                        // Voting count of ele1
        int count2 = 0;                        // Voting count of ele2

        // First pass: Find potential candidates
        for (int i = 0; i < n; i++) {

            if (count1 == 0 && nums[i] != ele2) {
                ele1 = nums[i];                // Select first candidate
                count1++;                      // Increase its vote
            }

            else if (count2 == 0 && nums[i] != ele1) {
                ele2 = nums[i];                // Select second candidate
                count2++;                      // Increase its vote
            }

            else if (ele1 == nums[i]) {
                count1++;                      // Increase first candidate's vote
            }

            else if (ele2 == nums[i]) {
                count2++;                      // Increase second candidate's vote
            }

            else {
                count1--;                      // Cancel first candidate's vote
                count2--;                      // Cancel second candidate's vote
            }
        }

        // Reset counters for actual frequency calculation
        count1 = 0;                             // Reset first counter
        count2 = 0;                             // Reset second counter

        // Second pass: Verify candidates
        for (int i = 0; i < n; i++) {

            if (nums[i] == ele1) {
                count1++;                      // Count actual frequency of ele1
            }

            else if (nums[i] == ele2) {
                count2++;                      // Count actual frequency of ele2
            }
        }

        // Check which candidates satisfy the condition
        if (count1 > n / 3) {
            ans.add(ele1);                     // Add first majority element
        }

        if (count2 > n / 3) {
            ans.add(ele2);                     // Add second majority element
        }

        return ans;                             // Return final answer
    }
}