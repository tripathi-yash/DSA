class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int write = 0;
        for(int read = 0; read < arr.length; read++){
            
            if(arr[read] != 0){
            
                int temp = arr[read];
                arr[read] = arr[write];
                arr[write] = temp;
                
                write++;
                
            }
        }
    }
}