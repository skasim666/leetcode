
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;

        if (n == 0) return 0;

        int longest = 0;                 // Declare before the loop

        for (int i = 0; i < n; i++) {
            set.add(nums[i]);            // Add elements to HashSet
        }

        for (int current : set) {        // Traverse HashSet

            if (!set.contains(current - 1)) {

                int count = 1;

                while (set.contains(current + 1)) {  // Missing )
                    count++;
                    current++;
                }

                longest = Math.max(longest, count); // Update longest
            }
        }

        return longest;
    }
}
