class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        List<Integer> lastRow = new ArrayList<>();

        for(int i=0; i<34; i++){

            List<Integer> newList = new ArrayList<>();
            newList.add(1);

            for(int j=1; j<i; j++){
                newList.add(lastRow.get(j-1) + lastRow.get(j));
            }


            if(i>0) newList.add(1);
            lastRow = newList;
            
            if(i==rowIndex) break;
        }

        return lastRow;
    }
}