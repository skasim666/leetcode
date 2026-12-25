import java.util.*;

class Solution {

    public List<List<Integer>> generate(int n) {

        List<List<Integer>> ans = new ArrayList<>(); // Store complete triangle

        for (int row = 0; row < n; row++) {

            long value = 1; // First element of every row is 1

            List<Integer> tempList = new ArrayList<>(); // Store current row

            tempList.add(1); // Add first element

            for (int col = 1; col <= row; col++) {

                value = value * (row - col + 1) / col;
                // Calculate next element using previous element

                tempList.add((int) value); // Add calculated element
            }

            ans.add(tempList); // Add current row to complete triangle
        }

        return ans; // Return complete triangle
    }
}