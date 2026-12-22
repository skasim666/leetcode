class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        ArrayList<Integer> ans = new ArrayList<>();

        int n = matrix.length;
        int m = matrix[0].length;

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = m - 1;

        while (top <= bottom && left <= right) {//  Continue while unvisited rows and columns exist

            // 1. Left to Right
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }
            top++;  // Move top boundary down

            // 2. Top to Bottom
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }
            right--;  // Move right boundary left

            // 3. Right to Left
            if (top <= bottom) {// Check whether an unvisited bottom row exists 
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;  // Move bottom boundary up
            }

            // 4. Bottom to Top
            if (left <= right) {// Check whether an unvisited left column exists
                for (int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;  // Move left boundary right
            }
        }

        return ans;
    }
}