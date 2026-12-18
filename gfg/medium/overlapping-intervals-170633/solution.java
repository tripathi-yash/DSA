class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        int n = arr.length;
        
        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));
        
        for(int i=0; i<n; i++){
            int start = arr[i][0];
            int end = arr[i][1];
            
            if(!ans.isEmpty() && ans.get(ans.size()-1).get(1) >= end){
                continue;
            }
            
            for(int j=i+1; j<n; j++){
                if(end >= arr[j][0]){
                    end = Math.max(end, arr[j][1]);
                }
                else {
                    break;
                }
            }
            
            ans.add(new ArrayList<>(Arrays.asList(start, end)));
        }
        
        return ans;
    }
}