# Largest Number At Least Twice of Others

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` where the largest integer is **unique**.

Determine whether the largest element in the array is **at least twice** as much as every other number in the array. If it is, return *the **index** of the largest element, or return* `-1` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,6,1,0]
Output: 1
Explanation: 6 is the largest integer.
For every other number in the array x, 6 is at least twice as big as x.
The index of value 6 is 1, so we return 1.

```

 **Example 2:** 

```
Input: nums = [1,2,3,4]
Output: -1
Explanation: 4 is less than twice the value of 3, so we return -1.

```

 

 **Constraints:** 

- `2 <= nums.length <= 50`
- `0 <= nums[i] <= 100`
- The largest element in `nums` is unique.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.4 MB (beats 89.49%)  
**Submitted:** 2026-12-18T16:05:18.108Z  

```java
class Solution {
    public int dominantIndex(int[] nums) {
        
        int maxi,maxi2;

        if(nums[0] > nums[1]) {
            maxi=0;
            maxi2 =1;
        }else{
            maxi = 1;
            maxi2 = 0;
        }

        for(int i=2; i<nums.length; i++){
            if(nums[maxi] < nums[i]) { 
                maxi2 = maxi;
                maxi = i;
                }
            else if(nums[maxi2] < nums[i] && maxi != maxi2 ) maxi2 = i;
        }

        if(nums[maxi]/2 < nums[maxi2]) return -1;

        return maxi;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/largest-number-at-least-twice-of-others/)