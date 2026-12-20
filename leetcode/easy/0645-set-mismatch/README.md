# Set Mismatch

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in **repetition of one** number and **loss of another** number.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return *them in the form of an array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,2,4]
Output: [2,3]

```

 **Example 2:** 

```
Input: nums = [1,1]
Output: [1,2]

```

 

 **Constraints:** 

- `2 <= nums.length <= 104`
- `1 <= nums[i] <= 104`

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 38.69%)  
**Memory:** 46.7 MB (beats 89.73%)  
**Submitted:** 2026-12-20T19:55:51.973Z  

```java
class Solution {
    public int[] findErrorNums(int[] nums) {
        
        int[] ans = new int[2];
        int n = nums.length, actualSum = 0, uniqueSum = 0; 
        int expectedSum = n * (n+1)/2;

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            actualSum += nums[i];
            set.add(nums[i]);
        }

        for(int val : set) uniqueSum += val;

        ans[0] = actualSum - uniqueSum;
        ans[1] = expectedSum - uniqueSum;

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/set-mismatch/)