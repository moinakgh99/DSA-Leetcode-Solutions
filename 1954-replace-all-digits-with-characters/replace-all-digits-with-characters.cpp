class Solution {
public:
    string replaceDigits(string s) {
        int n = s.length();
        string res = "";

        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) res += s[i];
            else {
                int num = s[i] - '0';
                char ch = s[i-1] + num;
                res += ch;
            }
        }

        return res;
    }
};