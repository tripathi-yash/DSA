class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        
        int maxCandy = 0;

        for(int val : candies){
            if(val > maxCandy) 
                maxCandy = val;
        }

        List<Boolean> res = new ArrayList<>();

        for(int val : candies){

            if( val + extraCandies >= maxCandy){
                res.add(true);
            } else 
                res.add(false);
        }

        return res;
    }
}