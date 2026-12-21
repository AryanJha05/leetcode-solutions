class Solution {
    public int countGoodArrays(int[] nums) {

        int mod = 1000000000 + 7;
        long[] dp = new long[102];

        for(int i = 1; i <= nums[0]; i++) dp[i] = 1;

        for(int i = 1; i < nums.length; i++){
            long[] curr_arr = new long[102];

            for(int j = 1; j <= nums[i]; j++) curr_arr[j] = (dp[j - 1] + dp[j] + dp[j + 1]) % mod;

            dp = curr_arr;
        }

        long sum = 0;

        for(int j = 1; j <= nums[nums.length - 1]; j++) sum = (sum + dp[j]) % mod;

        return (int) sum;
    }
}