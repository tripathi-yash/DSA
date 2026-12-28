# Concatenation of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` of length `n`, you want to create an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n` (**0-indexed**).

Specifically, `ans` is the **concatenation** of two `nums` arrays.

Return *the array* `ans`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,1]
Output: [1,2,1,1,2,1]
Explanation: The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
- ans = [1,2,1,1,2,1]
```

 **Example 2:** 

```
Input: nums = [1,3,2,1]
Output: [1,3,2,1,1,3,2,1]
Explanation: The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
- ans = [1,3,2,1,1,3,2,1]

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 1000`
- `1 <= nums[i] <= 1000`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 97.88%)  
**Memory:** 46.6 MB (beats 51.97%)  
**Submitted:** 2026-12-28T06:24:06.891Z  

```java
class Solution {
    public int[] getConcatenation(int[] nums) {
        
        int[] newNums = new int[2*nums.length];

        for(int i=0; i<nums.length; i++){
            newNums[i] = nums[i];
            newNums[i+nums.length] = nums[i];
        }

        return newNums;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/concatenation-of-array/)