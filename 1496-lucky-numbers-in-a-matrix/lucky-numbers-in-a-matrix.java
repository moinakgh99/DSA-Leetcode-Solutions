class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        ArrayList<Integer> list = new ArrayList<>();

        int row[] = new int[m*n];
        int col[] = new int[m*n];

        // pehle row k heesab se minimum dhundenga ...
        for(int i = 0; i < m; i++) {
            int mn = Integer.MAX_VALUE;
            for(int j = 0; j < n; j++) {
                mn = Math.min(mn, matrix[i][j]);
            }

            row[i] = mn;
        }

        // ab column k heesab se maximum dhudenga ....
        for(int j = 0; j < n; j++) {
            int mx = Integer.MIN_VALUE;
            for(int i = 0; i < m; i++) {
                mx = Math.max(mx, matrix[i][j]);
            }

            col[j] = mx;
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == row[i] && matrix[i][j] == col[j]) list.add(row[i]);
            }
        } 

        return list;
    }
}