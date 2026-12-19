class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder str = new StringBuilder();

        for(int i=0; i<words.length; i++){
            for(int j=0; j<words[i].length(); j++){
                str.append(words[i].charAt(j));
            }

            if(str.length() == s.length()){
                return s.equals(str.toString());
            }
            else if(str.length()>s.length()){
                return false;
            }
        }

        return false;
    }
}