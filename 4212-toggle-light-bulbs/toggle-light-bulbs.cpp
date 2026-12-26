class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        int n = bulbs.size();
        vector<int> res;

        vector<int> arr(101, 0);

        for(int x : bulbs) arr[x]++;

        for(int i = 0; i < arr.size(); i++) {
            if(arr[i] % 2 != 0) res.push_back(i);
        }

        return res;
    }
};