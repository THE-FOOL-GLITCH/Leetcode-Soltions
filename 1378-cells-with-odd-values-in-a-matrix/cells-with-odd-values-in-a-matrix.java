class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] mat = new int[m][n];
        for(int[] pair : indices){
            int r = pair[0];
            int c = pair[1];
            for(int i = 0;i<n;i++){
                mat[r][i] += 1;
            }
            for(int i = 0;i<m;i++){
                mat[i][c] += 1;
            }

        }
        int count = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(mat[i][j]%2!=0){
                    count += 1;
                }
            }
        }
        return count;
    }
}