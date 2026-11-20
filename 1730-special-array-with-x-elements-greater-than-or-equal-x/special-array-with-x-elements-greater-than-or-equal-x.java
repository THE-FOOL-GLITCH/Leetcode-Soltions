class Solution {
    public int specialArray(int[] nums) {
        bubblesort(nums);
        int n = nums.length;
        for(int i = 1;i<=n;i++){
            int index = binarysearch(nums,i);
            if(i==(n-index)){
                return i;
            }
        }
        return -1;
        

    }
    static void bubblesort(int[] arr){
        for(int i = 0;i<arr.length-1;i++){
            boolean swapped = false;
            for(int j = 0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
    }
    static int binarysearch(int[] nums,int target){
        int low = 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if (nums[mid] < target) {
            low = mid + 1;
            } else {
            high = mid - 1;
            }
        }
        return low;
    }
}