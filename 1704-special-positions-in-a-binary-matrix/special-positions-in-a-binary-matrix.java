class Solution {
    public int numSpecial(int[][] mat) {
        int m = mat.length, n = mat[0].length;

        int c = 0;

        // Brute Force ....
        /*
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 0) continue; 

                Boolean good = true;
                for(int row = 0; row < m; row++) {
                    if(row != i && mat[row][j] == 1) {
                        good = false;
                        break;
                    }
                }

                for(int col = 0; col < n; col++) {
                    if(col != j && mat[i][col] == 1) {
                        good = false;
                        break;
                    }
                }

                if(good) c++;
            }
        }  

        return c;
        */


        // Optimised Approach ....
        int row[] = new int[m];
        int col[] = new int[n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 0) continue;
                else {
                    row[i]++;
                    col[j]++;
                }
            }
        } 

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 1) {
                    if(row[i] == 1 && col[j] == 1) c++;
                }
            }
        }

        return c;
    }
}