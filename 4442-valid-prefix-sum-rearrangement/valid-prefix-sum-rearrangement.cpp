class Solution {
public:
    vector<int> rearrangeArray(vector<int>& nums, long long k) {
        int n = nums.size();
        long long total = 0;
        for (int x : nums) total += x;

        if (total == k) return {};

        sort(nums.begin(), nums.end());

        long long prefix = 0;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            if (prefix != k) continue;

            // a strictly larger element exists later -> swap it in
            if (nums[n - 1] > nums[i]) {
                swap(nums[i], nums[n - 1]);
                return nums;
            }

            // all later elements equal nums[i], but a smaller one exists
            if (nums[0] < nums[i]) {
                rotate(nums.begin(), nums.begin() + 1, nums.begin() + i + 2);
                return nums;
            }

            // all elements equal -> every arrangement hits k
            return {};
        }

        return nums;
    }
};