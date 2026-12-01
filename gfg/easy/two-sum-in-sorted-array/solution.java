import java.util.*;

class Solution {
    public ArrayList<Integer> twoSum(int[] arr, int target) {
        // code here
        int left = 0, right = arr.length-1;
        
        while(left < right){
        
            int sum = arr[left] + arr[right]; 
            
            if(sum == target){
                return new ArrayList<Integer>(Arrays.asList(left+1,right+1));
            }
            else if(sum < target) left++;
            else right--;
            
        }
        
        return new ArrayList<Integer>(Arrays.asList(-1,-1));

    }
}