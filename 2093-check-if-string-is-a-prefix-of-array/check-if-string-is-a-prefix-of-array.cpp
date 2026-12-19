class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        int n = s.size();
        string s2 = "";

        for(auto &it : words) {
            s2 += it;

            if(s2.size() >= n) break;
        }

        return s == s2;
    }
};