class Solution {
    public int mySqrt(int x) {
        return sq(x);
    }
    static int sq(int x){
        if(x==0||x==1){
            return x;
        }
        int low = 1;
        int high = x/2;
        while(low<=high){
            int mid = low + (high-low)/2;
            long a = (long)mid*mid;
            if(a<x){
                low = mid+1;
            }else if(a>x){
                high = mid-1;
            }else{
                return mid;
            }      
        }
        return high;
    }
}