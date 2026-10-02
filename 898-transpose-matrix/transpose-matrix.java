class Solution {
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] tmat = new int[n][m];
        for(int col=0;col<n;col++){
            for(int row =0;row<m;row++){
                tmat[col][row] = matrix[row][col];
            }
        }
        return tmat;
        }
    }
