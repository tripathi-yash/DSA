class Solution {
    public int countNegatives(int[][] grid) {
        
        int count = 0, m=grid.length, n=grid[0].length;
        
        for(int i=0; i<m*n; i++){
            if(grid[i/n][i%n]<0)count++;
        }

        return count;
    }
}