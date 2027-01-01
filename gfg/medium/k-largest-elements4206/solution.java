class Solution {
    public ArrayList<Integer> kLargest(int[] arr, int k) {
        // code here
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for(int i=0; i<arr.length; i++){
            
            minHeap.add(arr[i]);
            
            if(minHeap.size() > k){
                minHeap.poll();
            }
            
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int i=0; i<k; i++){
            ans.add(minHeap.poll());
        }
        
        Collections.reverse(ans);
        
        return ans;
    }
}
