class Solution {
    public int countNegatives(int[][] grid) {
        
        int count = 0, m=grid.length, n=grid[0].length,i=0,j=n-1;
        
        while(i<m ){
            if(j>=0 && grid[i][j] < 0){
                count++;
                j--;
            } else{
                i++;
                j = n-1;
            }
        }

        return count;
    }
}