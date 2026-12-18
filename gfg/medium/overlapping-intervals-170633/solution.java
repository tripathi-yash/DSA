class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        int n = arr.length;
        
        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));
        
        for(int i=0; i<n; i++){
            
            if(ans.isEmpty() || ans.get(ans.size()-1).get(1) < arr[i][0]){
                ans.add(new ArrayList<>(Arrays.asList(arr[i][0], arr[i][1])));
            }
            else{
                ArrayList<Integer> last = ans.get(ans.size()-1);
                last.set(1, Math.max(arr[i][1], last.get(1)));
            }
        }
        
        return ans;
    }
}