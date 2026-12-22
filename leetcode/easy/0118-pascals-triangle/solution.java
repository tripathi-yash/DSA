class Solution {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> lastRow = new ArrayList<>();;

        for(int i=0; i<numRows; i++){

            List<Integer> newList = new ArrayList<>();
            newList.add(1);

            for(int j=1; j<i; j++){
                newList.add(lastRow.get(j-1)+lastRow.get(j));
            }

            if(i > 0){
                newList.add(1);
            }

            lastRow = newList;
            ans.add(newList);
        }

        return ans;
    }
}