import java.util.*;

class Solution {

    public List<Integer> getRow(int rowIndex) {

        List<Integer> ans = new ArrayList<>(); // Store the row

        long value = 1; // First element is always 1

        ans.add(1); // Add first element

        for (int col = 1; col <= rowIndex; col++) {

            value = value * (rowIndex - col + 1) / col;
            // Calculate next element using previous element

            ans.add((int) value); // Add calculated element
        }

        return ans; // Return the required row
    }
}