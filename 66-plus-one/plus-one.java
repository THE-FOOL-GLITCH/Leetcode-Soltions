class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int carry = 1;
        for(int i = n-1;i>=0;i--){
            digits[i] += carry;
            if(digits[i]>=10){
                digits[i] = digits[i]%10;
                carry = 1;
            }else{
                carry = 0;
            }
        }
        if(carry == 1){
            int[] res = new int[n+1];
            res[0] = 1;
            return res;
        }
        return digits;
    }
}