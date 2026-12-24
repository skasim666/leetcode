
import java.util.*;

class Solution {

    // Calculate nCr
    public long nCr(int row, int col) {

        long res = 1;  // Store combination result

        for (int i = 0; i < col; i++) {

            res = res * (row - i);  // Multiply numerator

            res = res / (i + 1);  // Divide denominator
        }

        return res;  // Return final result
    }

    public List<Integer> getRow(int rowIndex) {

        List<Integer> ans = new ArrayList<>();  // Store required row

        for (int col = 0; col <= rowIndex; col++) {

            ans.add((int) nCr(rowIndex, col));  // Calculate each element
        }

        return ans;  // Return Pascal's Triangle row
    }
}
