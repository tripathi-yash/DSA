class Solution {
    public ArrayList<Integer> sumClosest(int[] arr, int target) {
        // code here
        
        Arrays.sort(arr);
        
        int n = arr.length, left = 0, right = n-1, minDiff = Integer.MAX_VALUE;
        int currSum = 0, diff = 0;
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        while(left < right){
            
            currSum = arr[left] + arr[right];
            
            if(currSum == target) {
                ans.clear();
                ans.add(arr[left]);
                ans.add(arr[right]);
                break;
            }
            else{
                diff = Math.abs(currSum - target);
                
                if(diff < minDiff){
                    minDiff = diff;
                    ans.clear();
                    ans.add(arr[left]);
                    ans.add(arr[right]);
                }
                
                if(currSum > target) right--;
                else left++;
            }
        }
        
        return ans;
    }
}