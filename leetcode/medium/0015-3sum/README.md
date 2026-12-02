# 3Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array nums, return all the triplets `[nums[i], nums[j], nums[k]]` such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.

Notice that the solution set must not contain duplicate triplets.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
Explanation: 
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
The distinct triplets are [-1,0,1] and [-1,-1,2].
Notice that the order of the output and the order of the triplets does not matter.

```

 **Example 2:** 

```
Input: nums = [0,1,1]
Output: []
Explanation: The only possible triplet does not sum up to 0.

```

 **Example 3:** 

```
Input: nums = [0,0,0]
Output: [[0,0,0]]
Explanation: The only possible triplet sums up to 0.

```

 

 **Constraints:** 

- 3 <= nums.length <= 3000
- -105 <= nums[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 38 ms (beats 23.38%)  
**Memory:** 58.6 MB (beats 67.82%)  
**Submitted:** 2026-12-02T12:31:58.550Z  

```java
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        Arrays.sort(nums);

        List<List<Integer>> ans = new  ArrayList<>();

        for(int i=0; i<nums.length; i++){

            if(i > 0 && nums[i] == nums[i-1]) continue;

            int left = i+1, right = nums.length-1;

            while(left < right){

                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0){

                    ans.add(new ArrayList(
                        Arrays.asList(nums[i],nums[left],nums[right]))
                        );

                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left-1]) left++; 
                    while(left < right && nums[right] == nums[right+1]) right--; 
                }
                else if(sum < 0) left++;
                else right--;
            }
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/3sum/)