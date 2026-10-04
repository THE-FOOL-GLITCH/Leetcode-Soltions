class Solution {
    public int[] sumZero(int n) {
        List<Integer> arr = new ArrayList<>();
        for(int i = 0;i<n/2;i++){
            arr.add(i+1);
            arr.add(-(i+1));
        }
        if(n%2!=0){
            arr.add(0);
        }
        int[] arr1 = new int[n];
        for(int i = 0;i<n;i++){
            arr1[i] = arr.get(i);
        }
        return arr1;
    }
}