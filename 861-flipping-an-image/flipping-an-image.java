class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;

        int mat[][] = new int[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                mat[i][j] = image[i][n-j-1];
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 1) mat[i][j] = 0;
                else mat[i][j] = 1;
            }
        }

        return mat;
    }
}