import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int ele : map.keySet()) { // Visit every key present

            if (map.get(ele) > n / 3) { // Check frequency
                ans.add(ele);          // Add majority element
            }
        }

        return ans;
    }
}