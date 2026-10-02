class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        return obbyrotation(mat,target);
    }
    static boolean obbyrotation(int[][] arr,int[][] arr2){
        int n = arr.length;
        for(int iter =0;iter<4;iter++){
            if(isequal(arr,arr2)){
                return true;
            }
            for(int i = 0;i<n;i++){
                for(int j = i+1;j<n;j++){
                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
            }
            for(int i = 0;i<n;i++){
                int left = 0;
                int right = n-1;
                while(left<right){
                    int temp = arr[i][left];
                    arr[i][left] = arr[i][right];
                    arr[i][right] = temp;
                    left++;
                    right--;
                }
            }
        }
        return false;
        
    }
    static boolean isequal(int[][] arr, int[][] arr2){
        int n = arr.length;
        for(int row =0;row<n;row++){
            for(int col = 0;col<n;col++){
                if(arr[row][col]!=arr2[row][col]){
                    return false;
                }
            }   
        }
        return true;
    }
}