# Contains Duplicate

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1]

 **Output:** true

 **Explanation:** 

The element 1 occurs at the indices 0 and 3.

 **Example 2:** 

 **Input:** nums = [1,2,3,4]

 **Output:** false

 **Explanation:** 

All elements are distinct.

 **Example 3:** 

 **Input:** nums = [1,1,1,3,3,4,3,2,4,2]

 **Output:** true

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 55.56%)  
**Memory:** 107.5 MB (beats 59.09%)  
**Submitted:** 2027-01-01T15:16:50.069Z  

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        
        Set<Integer> unique = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            if(unique.contains(nums[i])) return true;

            unique.add(nums[i]);
        }

        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate/)