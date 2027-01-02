# 132 Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of `n` integers `nums`, a **132 pattern** is a subsequence of three integers `nums[i]`, `nums[j]` and `nums[k]` such that `i < j < k` and `nums[i] < nums[k] < nums[j]`.

Return `true` *if there is a **132 pattern** in* `nums` *, otherwise, return* `false` *.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3,4]
Output: false
Explanation: There is no 132 pattern in the sequence.

```

 **Example 2:** 

```
Input: nums = [3,1,4,2]
Output: true
Explanation: There is a 132 pattern in the sequence: [1, 4, 2].

```

 **Example 3:** 

```
Input: nums = [-1,3,2,0]
Output: true
Explanation: There are three 132 patterns in the sequence: [-1, 3, 2], [-1, 3, 0] and [-1, 2, 0].

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 2 * 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 39 ms (beats 30.94%)  
**Memory:** 98.9 MB (beats 5.68%)  
**Submitted:** 2027-01-02T07:26:29.081Z  

```java
class Solution {
    public boolean find132pattern(int[] nums) {
        
        // input array has neg numbers; we want third > first(ith el) but < st.peek()(second)
        int third = Integer.MIN_VALUE; 

        int n = nums.length;
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1; i>=0; i--){

            if(nums[i] < third){
                return true;
            }

            // pop until top is the greatest el(second) or empty
            while(!stack.isEmpty() && nums[i] > stack.peek()){ 
                third = stack.pop(); 
            }

            stack.push(nums[i]); // we will push the NGE
        }

        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/132-pattern/)