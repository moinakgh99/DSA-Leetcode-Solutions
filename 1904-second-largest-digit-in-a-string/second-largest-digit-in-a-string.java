class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        int mx = -1, secMx = -1;
        for(int i = 0; i < n; i++) {
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                int dig = s.charAt(i) - '0';

                if(dig > mx) {
                    secMx = mx;
                    mx = dig;
                }
                else if(dig < mx && dig > secMx) secMx = dig;
            }
        }

        return secMx;
    }
}