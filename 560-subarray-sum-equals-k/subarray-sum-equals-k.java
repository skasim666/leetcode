

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>(); 
        int n = nums.length;   
        int sum = 0;               
        int count = 0;           

        map.put(0, 1);              

        for (int i = 0; i < n; i++) { 

            sum += nums[i];     

            int remainder = sum - k; // Find required previous prefix sum

            if (map.containsKey(remainder)) { // Check if required sum exists

                count += map.get(remainder);  // Add its frequency to count
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1); // Update prefix sum frequency
        }

        return count;                
}}