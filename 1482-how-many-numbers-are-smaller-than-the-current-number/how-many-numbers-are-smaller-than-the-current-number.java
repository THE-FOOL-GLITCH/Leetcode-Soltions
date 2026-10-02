class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        return find(nums);
    }
    static int[] find(int[] arr){
        int[] sol = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            int count = 0;
            for(int j = 0;j<arr.length;j++){
                if(i!=j && arr[j]<arr[i]){
                    count++;
                }
            }
            sol[i] = count;
        }
        return sol;
    }
}