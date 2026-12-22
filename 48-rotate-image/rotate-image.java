class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;  // Number of rows and columns

        // Step 1: Transpose the matrix
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {

                int temp = matrix[i][j];  // Store current element
                matrix[i][j] = matrix[j][i];  // Swap with its transpose position
                matrix[j][i] = temp;  // Complete the swap
            }
        }

        // Step 2: Reverse every row
        for (int i = 0; i < n; i++) {

            int left = 0;       // Starting column
            int right = n - 1;  // Ending column

            while (left < right) {

                int temp = matrix[i][left];  // Store left element
                matrix[i][left] = matrix[i][right];  // Move right element to left
                matrix[i][right] = temp;  // Move left element to right

                left++;   // Move towards right
                right--;  // Move towards left
            }
        }
    }
}