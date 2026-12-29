# Squares of a Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` sorted in **non-decreasing** order, return *an array of **the squares of each number** sorted in non-decreasing order*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].

```

 **Example 2:** 

```
Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]

```

 

 **Constraints:** 

- `1 <= nums.length <= 104`
- `-104 <= nums[i] <= 104`
- `nums` is sorted in **non-decreasing** order.

 

 **Follow up:** Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 46.6 MB (beats 72.28%)  
**Submitted:** 2026-12-29T05:02:59.478Z  

```java
class Solution {
    public int[] sortedSquares(int[] nums) {

        int start = 0, end = nums.length-1,idx=nums.length-1;
        int[] arr = new int[nums.length];
        
        while(start <= end){

            int st = nums[start], en = nums[end]; 

            if( st*st > en*en ){
                arr[idx] = st*st;
                start++;
            }
            else{
                arr[idx] = en*en;
                end--;
            }

            idx--;
        }

        return arr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/squares-of-a-sorted-array/)