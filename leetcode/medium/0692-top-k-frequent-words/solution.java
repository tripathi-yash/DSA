class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        
        int n = words.length;
        HashMap<String, Integer> map = new HashMap<>();

        for(String x: words){
            map.put(x, map.getOrDefault(x,0)+1);
        }

        PriorityQueue<Map.Entry<String,Integer>> minHeap = new PriorityQueue<>( // sorts by value in minHeap (asc)
            (a,b) -> a.getValue().equals(b.getValue()) // checks the value 
            ? b.getKey().compareTo(a.getKey()) // if equal -> sort alpha's (asc)
            : a.getValue() - b.getValue() // else puts smallest freq first to be polled first
        );

        for(Map.Entry<String,Integer> entry: map.entrySet()){

            minHeap.add(entry);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        List<String> ans = new ArrayList<>();
        while(minHeap.size() > 0){
            ans.add(minHeap.poll().getKey());
        }

        Collections.reverse(ans);
        return ans;
    }
}