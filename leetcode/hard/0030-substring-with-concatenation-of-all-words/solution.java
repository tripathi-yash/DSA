class Solution {

    private static boolean isFreqEqual(Map<String, Integer> mapW, Map<String, Integer> mapS){

        for(Map.Entry<String, Integer> entry: mapW.entrySet()){
            if(!entry.getValue().equals(mapS.get(entry.getKey()))){
                return false;
            }
        }

        return true;
    }

    public List<Integer> findSubstring(String s, String[] words) {
        
        Map<String, Integer> mapW = new HashMap<>();
        int wordLen = words[0].length();
        int wordSize = words.length;

        int window =  wordSize * wordLen;

        for(String w : words){
            mapW.put(w, mapW.getOrDefault(w,0)+1);
        }
        
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<wordLen; i++){

            Map<String, Integer> mapS = new HashMap<>();
            int leftOffset = i;

            for(int right=i; right<s.length()-wordLen+1; right+=wordLen){
                
                String currWord = s.substring(right,right+wordLen);
                mapS.put(currWord, mapS.getOrDefault(currWord,0)+1);

                if(right-leftOffset + wordLen > window){
                    String leftWord = s.substring(leftOffset,leftOffset+wordLen);
                    mapS.put(leftWord, mapS.get(leftWord) - 1);
                    leftOffset += wordLen;
                }

                if (right-leftOffset + wordLen == window){
                    if(isFreqEqual(mapW, mapS)){
                        ans.add(leftOffset);
                    }
                }
            }
        }
        return ans;
    }
}