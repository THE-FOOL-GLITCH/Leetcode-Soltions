class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] sol = {-1,-1};
        sol[0] = bs(nums,target,true);
        if(sol[0] !=-1){
            sol[1] = bs(nums,target,false);
        }
        return sol;
    }
    static int bs(int[] arr,int target,boolean findstartindex){
        int ans = -1;
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>target){
                high = mid-1;
            }else if(arr[mid]<target){
                low = mid+1;
            }else{
                ans = mid;
                if(findstartindex){
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }
        }
        return ans;
        
    }
}