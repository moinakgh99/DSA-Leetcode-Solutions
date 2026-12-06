class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int ans = Integer.MIN_VALUE;

        // Brute Force -> O(n2) ...
        /*
        for(int i = 0; i < n; i++) {
            int sum = 0;
            for(int j = i; j < n; j++) {
                sum += nums[j];
                ans = Math.max(ans, sum);
            }
        }

        return ans;
        */

        // Optmised Approach -> Kadanes Algo ...
        int sum = 0;
        
        for(int i = 0; i < n; i++) {
            sum += nums[i];

            ans = Math.max(ans, sum);
            if(sum < 0) sum = 0;
        }

        return ans;
    }
}