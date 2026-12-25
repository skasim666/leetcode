import java.util.*;

class Solution {

    // Helper function to calculate nCr
    public int nCr(int n, int r) {

        long res = 1; // Store combination result

        for (int i = 0; i < r; i++) {

            res = res * (n - i); // Multiply numerator

            res = res / (i + 1); // Divide denominator
        }

        return (int) res; // Return combination result
    }

    public List<List<Integer>> generate(int n) {

        List<List<Integer>> ans = new ArrayList<>(); // Store complete triangle

        for (int row = 0; row < n; row++) {

            List<Integer> tempList = new ArrayList<>(); // Store current row

            for (int col = 0; col <= row; col++) {

                tempList.add(nCr(row, col)); // Calculate each element
            }

            ans.add(tempList); // Add current row to triangle
        }

        return ans; // Return complete triangle
    }
}