class Solution {
    public boolean isPerfectSquare(int num) {
        if(num==1){
            return true;
        }
        int low = 1;
        int high = num/2;
        while(low<=high){
            int mid = low + (high-low)/2;
            long s = (long)mid*mid;
            if(s>num){
                high = mid-1; 
            }else if(s<num){
                low = mid+1;
            }else{
                return true;
            }
        }
        return false;
    }
}