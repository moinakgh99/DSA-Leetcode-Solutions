class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder res = new StringBuilder();

        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) res.append(s.charAt(i));
            else {
                int num = s.charAt(i) - '0';
                char ch = (char)(s.charAt(i-1) + num);
                res.append(ch);
            }
        }

        return res.toString();
    }
}