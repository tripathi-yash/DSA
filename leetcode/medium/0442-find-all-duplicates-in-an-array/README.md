# Find All Duplicates in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` of length `n` where all the integers of `nums` are in the range `[1, n]` and each integer appears **at most** **twice**, return *an array of all the integers that appears **twice***.

You must write an algorithm that runs in `O(n)` time and uses only *constant* auxiliary space, excluding the space needed to store the output

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,3,2,7,8,2,3,1]
Output: [2,3]

```

 **Example 2:** 

```
Input: nums = [1,1,2]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1]
Output: []

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 105`
- `1 <= nums[i] <= n`
- Each element in `nums` appears **once** or **twice**.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 96.44%)  
**Memory:** 56.9 MB (beats 93.98%)  
**Submitted:** 2026-12-19T09:45:49.921Z  

```java
class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            while(nums[i] != nums[nums[i]-1]){
                int swapIdx = nums[i]-1;
                int temp = nums[i];
                nums[i] = nums[swapIdx];
                nums[swapIdx] = temp;
            }
        }

        for(int i=0; i<nums.length; i++){
            if(nums[i]!=i+1){
                ans.add(nums[i]);
            }
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-all-duplicates-in-an-array/)