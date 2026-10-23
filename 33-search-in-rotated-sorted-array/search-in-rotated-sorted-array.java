class Solution {
    public int search(int[] nums, int target) {
        int pivot = peak(nums);
        if (nums[pivot] == target) {
            return pivot;
        }
        
        // If the target falls within the left sorted chunk
        if (pivot > 0 && target >= nums[0] && target <= nums[pivot - 1]) {
            return bs(nums, target, 0, pivot - 1);
        } else {
            // Otherwise, search the right sorted chunk
            return bs(nums, target, pivot, nums.length - 1);
        }
    }
    static int peak(int[] arr){
        int low = 0;
        int high = arr.length -1;
        while(low<high){
            int mid = low + (high-low)/2;
            if(arr[mid]>arr[high]){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }
    static int bs(int[] arr,int target,int l,int h){
        int low = l;
        int high = h;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>target){
                high = mid-1;
            }else if(arr[mid]<target){
                low = mid+1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}