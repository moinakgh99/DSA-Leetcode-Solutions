import java.util.Arrays;
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        // int idx = -1;
        
        // Simple O(n) solution ....
        /*
        for(int i = 0; i < n; i++) {
            if(nums[i] == target) idx = i;
        }

        return idx;
        */


        // Binary Search O(logn) ....

        // Wrong Solution, read ques carefully pls ....
        /*
        Arrays.sort(nums);
        int start = 0, end = n - 1;
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) start = mid + 1;
            else end = mid - 1;
        }

        return -1;
        */

        int start = 0, end = n-1;
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(nums[mid] == target) return mid;

            // checking is left sorted ??
            else if(nums[start] <= nums[mid]) {
                if(nums[start] <= target && target < nums[mid]) end = mid - 1;
                else start = mid + 1;
            } 
            
            // checking is right sorted ??
            else {
                if(target >= nums[mid] && target <= nums[end]) start = mid + 1;
                else end = mid - 1;
            }
        }

        return -1;
    }
}