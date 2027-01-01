# Top K Frequent Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` and an integer `k`, return *the* `k` *most frequent elements*. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,1,1,2,2,3], k = 2

 **Output:** [1,2]

 **Example 2:** 

 **Input:** nums = [1], k = 1

 **Output:** [1]

 **Example 3:** 

 **Input:** nums = [1,2,1,2,1,2,3,1,3,2], k = 2

 **Output:** [1,2]

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`
- `k` is in the range `[1, the number of unique elements in the array]`.
- It is **guaranteed** that the answer is **unique**.

 

 **Follow up:** Your algorithm's time complexity must be better than `O(n log n)`, where n is the array's size.

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 17.28%)  
**Memory:** 47.5 MB (beats 13.08%)  
**Submitted:** 2027-01-01T10:08:01.683Z  

```java
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int x: nums){
            map.put(x, map.getOrDefault(x,0)+1);
        }

        List<Map.Entry<Integer, Integer>> sortedList = map
            .entrySet()
            .stream()
            .sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
            .toList();

        int[] ans = new int[k];
        int i=0;
        for(Map.Entry<Integer, Integer> entry: sortedList){
            if(i == k) break;
            ans[i++] = entry.getKey();
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/top-k-frequent-elements/)