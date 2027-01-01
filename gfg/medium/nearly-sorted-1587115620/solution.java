class Solution {
    public void nearlySorted(int[] arr, int k) {
        // code here
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        int n = arr.length;
        
        for(int i=0; i<k; i++) minHeap.add(arr[i]);
        
        int x=0; 
        for(int j=k; j<n; j++){
            
            minHeap.add(arr[j]);
            arr[x++] = minHeap.peek();
            minHeap.poll();
        }
        
        while(minHeap.size() > 0){
            arr[x++] = minHeap.poll();
        }
    }
}
