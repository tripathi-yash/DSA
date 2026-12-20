class Solution {
    public void duplicateZeros(int[] arr) {
        
        int n = arr.length, i=0,k=0;
        int[] temp = new int[n];

        while(i<n){
            if(arr[k] == 0){
                temp[i++] = 0;
                if(i<n-1) temp[i++] = 0;
            }else{
                temp[i++] = arr[k];
            }
            k++;
        }

        for(int j=0; j<n; j++){
            arr[j] = temp[j]; 
        }
    }
}