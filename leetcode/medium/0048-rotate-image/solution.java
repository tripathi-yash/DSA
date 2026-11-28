class Solution {
    public void rotate(int[][] matrix) {
        
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix.length; j++){

               if(i>j) {
                    int temp = matrix[j][i];
                    matrix[j][i] = matrix[i][j];
                    matrix[i][j] = temp;
               } 
            }
        }

        for(int i=0; i<matrix.length; i++){
            int[] temp = matrix[i];
            int k=0, j=matrix.length-1;

            while(k < j){

                int aux = temp[k];
                temp[k] = temp[j];
                temp[j] = aux;

                k++;
                j--;
            }
        }
    }
}