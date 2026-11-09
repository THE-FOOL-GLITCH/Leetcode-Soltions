class Solution {
    public boolean checkIfExist(int[] arr) {
        bubblesort(arr);
        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] * 2;
            int targetIndex = bs(arr, target);
            
            if (targetIndex != -1 && targetIndex != i) {
                return true;
            }
        }
        return false;
        
    }
    static void bubblesort(int[] arr){
        int n = arr.length-1;
        for(int i =0;i<n;i++){
            boolean swapped = false;
            for(int j = 0;j<n-1-i;j++){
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
    static int bs(int[] arr, int target){
        int low = 0;
        int high = arr.length-1;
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