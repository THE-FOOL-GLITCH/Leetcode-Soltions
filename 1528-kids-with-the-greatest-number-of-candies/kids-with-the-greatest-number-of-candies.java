class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> result = new ArrayList<>();
        int highest = max(candies);
        for(int i = 0;i<candies.length;i++){
            if(candies[i]+extraCandies >= highest){
                result.add(true);
            }else{
                result.add(false);
            }
        }
        return result;

    }
    static int max(int[] arr){
        int m = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>m){
                m = arr[i];
            }
        }
        return m;
    }
}