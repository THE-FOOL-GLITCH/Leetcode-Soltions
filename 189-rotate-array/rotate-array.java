class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if(k>n){
            k %= n;
        }
        int[] pre = new int[n-k];
        int[] post = new int[k];
        for(int i = 0;i<n;i++){
            if(i<n-k){
                pre[i]=nums[i];
            }else{
                post[i-(n-k)] = nums[i];
            }
        }
        for(int i=0;i<n;i++){
            if(i<k){
                nums[i] = post[i];
            }else{
                nums[i] = pre[i-k];
            }
        }
    }
}