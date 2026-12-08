class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        
        vector<long long> prefix(n);
        prefix[0] = nums[0];
        
        for(int i = 1; i < n; i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }
        
        long long ans = LLONG_MAX;
        int idx = -1;
        
        for(int i = 0; i < n; i++) {
            long long a = prefix[i] / (i+1);

            long long b = 0;
            if(i != n-1) b = (prefix[n-1] - prefix[i]) / (n-i-1);
            
            long long diff = abs(a-b);
            
            if(diff < ans) {
                ans = diff;
                idx = i;
            }
        }
        
        return idx;
    }
};