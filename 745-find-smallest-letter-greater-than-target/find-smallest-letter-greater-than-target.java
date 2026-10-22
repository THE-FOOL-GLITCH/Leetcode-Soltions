class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        return bs(letters,target);
    }
    static char bs(char[] arr,char target){
        int low = 0;
        int high = arr.length-1;
        if(target>=arr[arr.length-1]){
                return arr[0];
            }
        while(low<=high){
            int mid = low + (high-low)/2;
            if(target>=arr[mid]){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return arr[low];
    }
}