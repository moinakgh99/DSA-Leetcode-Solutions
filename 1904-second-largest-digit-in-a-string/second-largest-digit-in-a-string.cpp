class Solution {
public:
    int secondHighest(string s) {
        int n = s.size();

        vector<int> res;
        for(int i = 0; i < n; i++) {
            if(s[i] >= '0' && s[i] <= '9') res.push_back(s[i] - '0');
        }

        sort(res.begin(), res.end());

        int mx = -1, secMx = -1;
        for(int i = 0; i < res.size(); i++) {
            if(res[i] > mx) {
                secMx = mx;
                mx = res[i];
            }
        }

        return secMx;
    }
};