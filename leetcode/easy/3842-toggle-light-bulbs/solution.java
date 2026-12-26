class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] state = new boolean[101];

        for(int i=0; i<bulbs.size(); i++){
            int x = bulbs.get(i);
            state[x] = !state[x];
        }

        List<Integer> ans = new ArrayList<>();
        for(int i=1; i<101; i++){
            if(state[i]) ans.add(i); 
        }

        return ans;
    }
}