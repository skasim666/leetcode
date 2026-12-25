
class Solution {

    public List<List<Integer>> generate(int n) {

        List<List<Integer>> ans = new ArrayList<>();

        for (int row = 0; row < n; row++) {

            long value = 1;

            List<Integer> tempList = new ArrayList<>();

            for (int col = 0; col <= row; col++) {

                tempList.add((int) value);

                value = value * (row - col) / (col + 1);
            }

            ans.add(tempList);
        }

        return ans;
    }
}