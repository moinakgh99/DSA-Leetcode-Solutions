class Solution {
    public int countNegatives(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        int c = 0;

        /*
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] < 0) c++;
            }
        }

        return c;
        */

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] < 0) list.add(grid[i][j]);
            }
        }

        return list.size();
    }
}