
class Solution {
public:

    unordered_map<int, vector<int>> adj;
    vector<int> path;

    void dfs(int node) {

        while (!adj[node].empty()) {

            int next = adj[node].back();

            adj[node].pop_back();

            dfs(next);
        }

        path.push_back(node);
    }

    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {

        unordered_map<int, int> inDegree, outDegree;

        // Step 1: Build graph
        for (auto &p : pairs) {

            int u = p[0];
            int v = p[1];

            adj[u].push_back(v);

            outDegree[u]++;
            inDegree[v]++;
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (auto &p : pairs) {

            int node = p[0];

            if (outDegree[node] == inDegree[node] + 1) {
                start = node;
                break;
            }
        }

        // Step 3: DFS
        dfs(start);

        // Step 4: Reverse the path
        reverse(path.begin(), path.end());

        // Step 5: Construct answer
        vector<vector<int>> ans;

        for (int i = 1; i < path.size(); i++) {

            ans.push_back({
                path[i - 1],
                path[i]
            });
        }

        return ans;
    }
};
