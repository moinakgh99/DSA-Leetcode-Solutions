class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length, m = mat[0].length;

        // Brute Force ...
        /*
        int sum = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(i == j) sum += mat[i][j];
                else if(i + j == n-1) sum += mat[i][j];
            }
        }

        return sum;
        */


        // Optimised Approach ...
        int sum = 0;
        for(int i = 0; i < n; i++) {
            // Primary diagonal -> ( i == j )
            sum += mat[i][i];

            // Secondary Diagonal ... ( i + j == n - 1 )
            if(i != n-i-1) sum += mat[i][n-i-1];
        }

        return sum;
    }
}