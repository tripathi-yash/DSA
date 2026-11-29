class Solution {
    public int countValidStrings(int n, int k) {

        long total = 1;

        for(int j=0; j<k; j++){
            total = (total % (1000000007) * 26) % (1000000007);
        }
        
        for(int i=k; i<n; i++){
            
            total = (total % (1000000007) * 25) % (1000000007);          
        }

        return (int) total;
    }
}