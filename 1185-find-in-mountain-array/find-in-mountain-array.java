/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int low = 0;
        int high = mountainArr.length()-1;
        int peak;
        while(low<high){
            int mid = low + (high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1)){
                low = mid+1;
            }else if(mountainArr.get(mid)>mountainArr.get(mid+1)){
                high = mid;
            }else{
                peak = mid;
            }
        }
        peak = low;
        int index1 = bs(target,mountainArr,0,peak,true);
        if(index1 != -1){
            return index1;
        }
        int index2 = bs(target,mountainArr,peak+1,mountainArr.length()-1,false);
        return index2;
    }
    static int bs(int target,MountainArray mountainArr,int l,int h,boolean A){
        int low = l;
        int high = h;
        while(low<=high){
            int mid = low + (high-low)/2;
            int midvalue = mountainArr.get(mid);
            if(A){
                if(midvalue<target){
                    low = mid+1;
                }else if(midvalue>target){
                    high = mid-1;
                }else{
                    return mid;
                }
            }else{
                if(midvalue<target){
                    high = mid-11;
                }else if(midvalue>target){
                    low = mid+1;
                }else{
                    return mid;
                }
            }
        }
        return -1;
    }
}