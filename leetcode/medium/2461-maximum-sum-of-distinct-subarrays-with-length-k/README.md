# Maximum Sum of Distinct Subarrays With Length K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `k`. Find the maximum subarray sum of all the subarrays of `nums` that meet the following conditions:

- The length of the subarray is k, and
- All the elements of the subarray are distinct.

Return  *the maximum subarray sum of all the subarrays that meet the conditions**.*  If no subarray meets the conditions, return `0`.

 *A  **subarray**  is a contiguous non-empty sequence of elements within an array.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: The subarrays of nums with length 3 are:
- [1,5,4] which meets the requirements and has a sum of 10.
- [5,4,2] which meets the requirements and has a sum of 11.
- [4,2,9] which meets the requirements and has a sum of 15.
- [2,9,9] which does not meet the requirements because the element 9 is repeated.
- [9,9,9] which does not meet the requirements because the element 9 is repeated.
We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions

```

 **Example 2:** 

```
Input: nums = [4,4,4], k = 3
Output: 0
Explanation: The subarrays of nums with length 3 are:
- [4,4,4] which does not meet the requirements because the element 4 is repeated.
We return 0 because no subarrays meet the conditions.

```

 

 **Constraints:** 

- 1 <= k <= nums.length <= 105
- 1 <= nums[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 41 ms (beats 57.91%)  
**Memory:** 97.7 MB (beats 83.87%)  
**Submitted:** 2026-12-02T14:46:50.084Z  

```java
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

       long maxi = Long.MIN_VALUE;
       long sum = 0;
       int n = nums.length;

       HashMap<Integer, Integer> map = new HashMap<>();

       for(int i=0; i<k; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            sum += nums[i];
       } 
       
       if(map.size() == k) maxi = Math.max(maxi, sum);
       else maxi = 0;

       for(int j=k; j<n; j++){
            
            map.put(nums[j], map.getOrDefault(nums[j],0)+1);
            
            if(map.get(nums[j-k]) > 1) {
                map.put(nums[j-k], map.get(nums[j-k])-1); 
            }
            else map.remove(nums[j-k]);

            sum += nums[j] - nums[j-k];
            
            if(map.size() == k) maxi = Math.max(maxi, sum);
       }

       return maxi;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)