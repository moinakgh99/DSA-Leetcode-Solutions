import java.util.*;
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int n = mat.length, m = mat[0].length;

        if(r*c != n*m) return mat;

        int newMat[][] = new int[r][c];
        ArrayList<Integer> arr = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                arr.add(mat[i][j]);
            }
        }

        int k = 0;
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                newMat[i][j] = arr.get(k);
                k++;
            }
        }

        return newMat;
    }
}