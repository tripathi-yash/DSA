class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        
        int n = num.length;
        int carry = 0, i=n-1;

        int kLen = Integer.toString(k).length();
        int maxLen = (kLen>n)?kLen+1:n+1;
        int[] add = new int[maxLen];
        int idx = maxLen-1;
        
        while(i>=0 || k!=0 || carry > 0){

            int dig = (i>=0)?num[i]:0;
            int currVal = dig + (k%10) + carry;

            carry = currVal / 10;
            add[idx] = currVal % 10;
    
            k /= 10;
            i--;
            idx--;
        }


        List<Integer> res = new ArrayList<>();
        int start = (idx < 0 ? 0 : 1);

        for(int j=start; j<maxLen; j++){
            res.add(add[j]);
        }

        return res;
    }
}