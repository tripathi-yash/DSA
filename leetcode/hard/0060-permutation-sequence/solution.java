class Solution {

    private int kthPerm = 0;
    private String getKthPerm(StringBuilder org, StringBuilder curr, int n, int k, boolean[] used){

        // base case 
        if( curr.length()==n){

            if(++kthPerm == k)
                return curr.toString();

            return ""; // if it's not the kth perm then return and conitue with other permutations
        }

        for(int i=0; i<n; i++){

            if(used[i]) 
                continue;

            curr.append(org.charAt(i));
            used[i] = true;

            String res = getKthPerm(org,curr,n,k,used);
            if(!res.isEmpty()) return res; // captures the kthPerm and returns immediately to the parent calls

            curr.deleteCharAt(curr.length()-1);
            used[i] = false;
        }

        // if the current choice is exhuasted return "" to the parrent calls, to continue to next choice
        return ""; 
    }

    public String getPermutation(int n, int k) {
        
        StringBuilder org = new StringBuilder();

        for(int i=1; i<=n; i++) org.append((char)(i+'0'));

        return getKthPerm(org,new StringBuilder(),n,k,new boolean[n]);
    }
}