class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int x: nums){
            map.put(x, map.getOrDefault(x,0)+1);
        }

        List<Map.Entry<Integer, Integer>> sortedList = map
            .entrySet()
            .stream()
            .sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
            .toList();

        int[] ans = new int[k];
        int i=0;
        for(Map.Entry<Integer, Integer> entry: sortedList){
            if(i == k) break;
            ans[i++] = entry.getKey();
        }

        return ans;
    }
}