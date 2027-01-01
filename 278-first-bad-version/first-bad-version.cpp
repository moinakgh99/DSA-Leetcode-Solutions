// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) {
        
        // TLE ...
        /*
        for(int i = 1; i <= n; i++) {
            if(isBadVersion(i)) return i;
        }

        return -1;
        */


        // Optimised Approach ..
        int s = 1, e = n;
        int res = -1;

        while(s <= e) {
            int mid = s + (e - s) / 2;

            if(isBadVersion(mid)) {
                res = mid;
                e = mid - 1;
            } else s = mid + 1;
        }

        return res;
    }
};