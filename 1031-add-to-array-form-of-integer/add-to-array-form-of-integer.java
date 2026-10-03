class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> arr = new ArrayList<>();
        for(int i = num.length-1;i>=0;i--){
            int n = num[i]+k;
            int rem = n%10;
            arr.add(0,rem);
            k = n/10;
        }
        while(k>0){
            arr.add(0,k%10);
            k /= 10;
        }
        return arr;
    }
}