class Solution {
    public void sortColors(int[] nums) {
        int zero = 0;
        int one = 0;
        int two = 0;
        int n = nums.length;
        int count = n-1;
        for(int i = 0;i<n;i++){
            if(nums[i]==0){
                zero++;
            }else if(nums[i]==1){
                one++;
            }else{
                two++;
            }
        }
        for(int i = count;i>=one+zero;i--){
            nums[i] = 2;
            count--;
        }
        for(int i = count;i>=zero;i--){
            nums[i] = 1;
            count--;
        }
        for(int i = 0;i<zero;i++){
            nums[i] = 0;
        }

    }
}