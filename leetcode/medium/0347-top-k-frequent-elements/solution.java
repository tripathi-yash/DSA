class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int x: nums){
            map.put(x, map.getOrDefault(x,0)+1);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> minHeap = new PriorityQueue<>(
            Map.Entry.comparingByValue()
        );

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){

            minHeap.add(entry);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        int[] ans = new int[k];
        int i=0;
        while(minHeap.size() > 0){
            ans[i++] = minHeap.poll().getKey();
        }
        return ans;
    }
}