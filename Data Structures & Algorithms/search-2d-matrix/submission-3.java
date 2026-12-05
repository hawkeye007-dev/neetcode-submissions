class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;
        int rLen = matrix.length;
        int cLen = matrix[0].length;

        // using 2 for loops and linear search
        // TC O(m*n) and SC O(1)

        for(int i=0;i<rLen;i++){
            for(int j=0;j<cLen;j++){
                if(target == matrix[i][j]) return true;
            }
        }
        return false;
    }
}
