/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return bs(n);
    }
    int bs(int n){
        int low = 1;
        int high = n;
        int bad = 0;
        while(low<=high){
            int mid = low + (high-low)/2;
            boolean baddie = isBadVersion(mid);
            if(baddie){
                bad = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return bad;
    }
}