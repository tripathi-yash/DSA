class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        int fstNegIdx = 0, n = arr.length;
        List<Integer> ans = new ArrayList<>();
        
        for(int i=k-1; i<n; i++){
            
            while(fstNegIdx < i && (fstNegIdx <= i-k || arr[fstNegIdx] >= 0)){
                fstNegIdx++;
            }
            
            if(fstNegIdx < n && arr[fstNegIdx] < 0){
                ans.add(arr[fstNegIdx]);
            }else ans.add(0);
        }
        
        return ans;
    }
}