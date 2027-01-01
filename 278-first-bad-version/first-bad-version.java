/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1, end = n;
        int res = -1;

        while(low <= end) {
            int mid = low + (end - low) / 2;

            if(isBadVersion(mid)) {
                res = mid;
                end = mid - 1;
            } else low = mid + 1;
        }

        return res;
    }
}