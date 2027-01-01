class Solution {
    public void reverseString(char[] s) {
        StringBuilder sb = new StringBuilder(new String(s));
        sb = sb.reverse();
        String str = sb.toString();
        
        for(int i=0; i<str.length(); i++){
            s[i] = str.charAt(i);
        }
    }
}