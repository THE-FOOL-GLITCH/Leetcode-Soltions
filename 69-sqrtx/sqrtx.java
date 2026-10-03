class Solution {
    public int mySqrt(int x) {
        int sq = 0;
        for(int i = 0;i<(x/2)+2;i++){
            if((long)i*i==x){
                sq = i;
                break;
            }else if((long)i*i>x){
                sq = i-1;
                break;
            }
        }
        return sq;
    }
}