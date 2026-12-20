class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long sum = 0;
        for(int i = 0; i < n; i++) {
            long mx = Integer.MIN_VALUE, mn = Integer.MAX_VALUE;

            for(int j = i; j < n; j++) {
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);

                sum += (mx - mn);
            }
        }

        return sum;
    }
}