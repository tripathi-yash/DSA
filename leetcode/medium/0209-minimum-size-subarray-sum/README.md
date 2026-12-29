# Minimum Size Subarray Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of positive integers `nums` and a positive integer `target`, return *the **minimal length** of a **subarray** whose sum is greater than or equal to* `target`. If there is no such subarray, return `0` instead.

 

Original
Java
 **Example 1:** 

```
Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

```

 **Example 2:** 

```
Input: target = 4, nums = [1,4,4]
Output: 1

```

 **Example 3:** 

```
Input: target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0

```

 

 **Constraints:** 

- `1 <= target <= 109`
- `1 <= nums.length <= 105`
- `1 <= nums[i] <= 104`

 

 **Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.86%)  
**Memory:** 68.6 MB (beats 77.89%)  
**Submitted:** 2026-12-29T11:17:53.114Z  

```java
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int miniSizeWindow = Integer.MAX_VALUE;
        int right = 0,left = 0, currSum = 0;

        while(right < nums.length){

            currSum += nums[right];

            while(currSum >= target){

                miniSizeWindow = Math.min(miniSizeWindow, right-left+1);
                currSum -= nums[left++];
            } 

            right++;
        }
        
        return miniSizeWindow == Integer.MAX_VALUE ? 0 : miniSizeWindow;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-size-subarray-sum/)