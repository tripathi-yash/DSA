# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary array `nums`, return *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `nums[i]` is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 62.90%)  
**Memory:** 52.1 MB (beats 26.01%)  
**Submitted:** 2026-12-18T15:13:06.065Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int maxi = 0, count = 0;
        
        for(int right=0; right<nums.length; right++){
            if(nums[right] == 0){
                count = 0;
            }
            else count++;
            
            maxi = Math.max(count, maxi);
        }

        return maxi;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)