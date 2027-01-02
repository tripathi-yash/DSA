class Solution {

    private static boolean isFreqEqual(Map<Character, Integer> mapS, Map<Character, Integer> mapP ){

        for(Map.Entry<Character, Integer> entry : mapP.entrySet()){
            if(!Objects.equals(mapS.get(entry.getKey()), entry.getValue())){ // prevents objects caching
                return false;
            }
        }

        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        
        List<Integer> ans = new ArrayList<>();
        if(s.length() < p.length()) return ans; // edge case

        Map<Character, Integer> mapP = new HashMap<>();
        for(char ch : p.toCharArray()){
            mapP.put(ch, mapP.getOrDefault(ch,0)+1);
        }

        int leftOffset=0;
        int k = p.length();


        Map<Character, Integer> mapS = new HashMap<>();
        for(int i=0; i<k; i++){
            char ch= s.charAt(i);
            mapS.put(ch, mapS.getOrDefault(ch,0)+1);
        }

        if(isFreqEqual(mapS, mapP)) ans.add(leftOffset);

        for(int right = k; right<s.length(); right++){

            char toAdd= s.charAt(right);
            char toRemove = s.charAt(leftOffset);

            mapS.put(toAdd, mapS.getOrDefault(toAdd,0)+1);
            mapS.put(toRemove, mapS.getOrDefault(toRemove,0)-1);

            leftOffset += 1; // next offset

            if(isFreqEqual(mapS, mapP)) ans.add(leftOffset); 

        }

        return ans;
    }
}
        