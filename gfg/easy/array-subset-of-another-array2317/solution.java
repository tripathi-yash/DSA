
class Solution {
    public boolean isArrayPresent(int a[], int b[]) {
        // code here
        HashMap<Integer,Integer> map = new HashMap<>();

       for(int x : b) map.put(x, map.getOrDefault(x,0)+1);

       for(int y : a) {
          if(map.containsKey(y)) {
              if(map.get(y) == 1) {
                  map.remove(y);
              } else 
                map.put(y, map.get(y)-1);
          }
       }
               
        return map.size() == 0;
    }
}
