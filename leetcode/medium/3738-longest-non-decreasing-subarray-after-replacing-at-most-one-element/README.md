# Longest Non-Decreasing Subarray After Replacing at Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You are allowed to replace **at most** one element in the array with any other integer value of your choice.

Return the length of the **longest non-decreasing subarray** that can be obtained after performing at most one replacement.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous one (if it exists).

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1,2]

 **Output:** 4

 **Explanation:** 

Replacing `nums[3] = 1` with 3 gives the array [1, 2, 3, 3, 2].

The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.

 **Example 2:** 

 **Input:** nums = [2,2,2,2,2]

 **Output:** 5

 **Explanation:** 

All elements in `nums` are equal, so it is already non-decreasing and the entire `nums` forms a subarray of length 5.

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`​​​​​​​

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 37.19%)  
**Memory:** 116.7 MB (beats 85.98%)  
**Submitted:** 2026-12-16T18:48:04.747Z  

```java
class Solution {
    public int longestSubarray(int[] nums) {
        
        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        suffix[n-1] = 1;

        for(int i=1; i<n; i++){
            if(nums[i]>=nums[i-1]) prefix[i] = prefix[i-1] + 1;
            else prefix[i] = 1;
        }

        for(int i=n-2; i>=0; i--){
            if(nums[i]<=nums[i+1]) suffix[i] = suffix[i+1] + 1;
            else suffix[i] = 1;
        }

        int ans = 1;

        for(int i=0; i<n; i++){
            ans = Math.max(ans, prefix[i]);
        } 

        for(int i=0; i<n; i++){

            int left = (i>0)?prefix[i-1]:0;
            int right = (i<n-1)?suffix[i+1]:0;

            ans = Math.max(ans,left+1);
            ans = Math.max(ans,right+1);

            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]){
                ans = Math.max(ans,left + 1 + right); 
            }
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)