

class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;

        int xor1 = 0;
        int xor2 = 0;

        for (int i = 0; i < n; i++) {

            xor1 = xor1 ^ i;       // XOR natural numbers 0 to n-1

            xor2 = xor2 ^ nums[i]; // XOR all array elements
        }

        xor1 = xor1 ^ n;           // Include last number n

        return xor1 ^ xor2;
    }
}
// also correct but above is slightly better
/*class Solution {
    public int missingNumber(int[] nums) {
       long n= nums.length;
       long sum=n*(n+1)/2;
       long arraySum=0;
       for(int ele : nums){
        arraySum+=ele;
       } 
    return(int)(sum-arraySum);
    }
}*/ 