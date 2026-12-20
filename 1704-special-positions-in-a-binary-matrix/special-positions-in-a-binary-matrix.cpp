class Solution {
public:
    int numSpecial(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();

        int c = 0;
        
        // Brute Force ...
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 0) continue;

                bool good = true;

                // checking row ...
                for(int row = 0; row < m; row++) {
                    if(row != i && mat[row][j] == 1) {
                        good = false;
                        break;
                    }
                }

                // Checking col ...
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
    }
};