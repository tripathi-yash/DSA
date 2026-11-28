class Solution {
    public int diagonalSum(int[][] mat) {
        
        int sum = 0;
        int n = mat.length;
        for(int i=0;i<n; i++){
            for(int j=0; j<n; j++){

                if(i == j || j == n-i-1) sum += mat[i][j]; 
            }
        }

        // if((mat.length & 1) == 1) sum -= mat[n/2][n/2];

        return sum;
    }
}