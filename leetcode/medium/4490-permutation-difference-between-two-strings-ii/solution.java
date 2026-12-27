class Solution {
    
    public long findPermutationDifference(String s, String t) {

        HashMap<Character,List<Integer>> sMap = new HashMap<>();
        HashMap<Character,List<Integer>> tMap = new HashMap<>();
        
        boolean[] map = new boolean[26]; 
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int cIdx = s.charAt(i)-'a';
            
            if(!map[cIdx]){
                map[cIdx] = !map[cIdx];
                
                List<Integer> newList = new ArrayList<>();
                newList.add(i);
                sMap.put(c, newList);
            }
            else {
                sMap.get(c).add(i);
            }
        }

        map = new boolean[26]; 
        for(int i=0; i<t.length(); i++){
            char c = t.charAt(i);
            int cIdx = t.charAt(i)-'a';
            

            if(!map[cIdx]){
                map[cIdx] = !map[cIdx];
                List<Integer> newList = new ArrayList<>();
                newList.add(i);
                tMap.put(c, newList);
            }
            else {
                tMap.get(c).add(i);
            }
        }
        
        long min = 0;
        for(char c : sMap.keySet()){
            
            List<Integer> currList = sMap.get(c);
            List<Integer> targetList = tMap.get(c);
            
            for(int k=0; k<currList.size(); k++){
                min += Math.abs(currList.get(k) - targetList.get(k));
            }
        }

        return min;
    }
}