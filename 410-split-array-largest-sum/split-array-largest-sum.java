class Solution {
    public int splitArray(int[] nums, int k) {
        return ls(nums,k);
    }
    static int ls(int[] arr,int k){
        int low = max(arr);
        int high = sum(arr);
        while(low<high){
            int mid = low + (high-low)/2;
            int piece = 1;
            int cs = 0;
            for(int i = 0;i<arr.length;i++){
                if(cs+arr[i]>mid){
                    cs = arr[i];
                    piece++;
                }else{
                    cs += arr[i];
                }
            }
            if(piece>k){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }
    static int max(int[] arr){
        int m = arr[0];
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>m){
                m = arr[i];
            }
        }
        return m;
    }
    static int sum(int[] arr){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }
}