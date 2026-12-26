class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        
        List<Integer> minRow = new ArrayList<>();
        List<Integer> minCol = new ArrayList<>();

        for(int i=0; i<matrix.length; i++){
                int min = Integer.MAX_VALUE; 
           for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] < min) {
                    min = matrix[i][j];
                }
           } 
           minRow.add(min);
        }

        for(int i=0; i<matrix[0].length; i++){
            int max = Integer.MIN_VALUE; 
           for(int j=0; j<matrix.length; j++){
                if(matrix[j][i] > max) {
                    max = matrix[j][i];
                }
           } 
           minCol.add(max);
        }

        List<Integer> ans = new ArrayList<>();

        outer:
        for(int val : minRow){
            for(int val2 : minCol){
                if(val == val2) {
                    ans.add(val);
                    break outer;
                }
            }
        }

        return ans;
    }
}