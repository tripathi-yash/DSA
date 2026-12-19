class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        HashSet<Integer> seen = new HashSet<>();

        for(int i=0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }

        for(int val : map.values()){
            if(seen.contains(val)) return false;
            seen.add(val);
        }

        return true;
    }
} 