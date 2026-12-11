# Smallest Subarray Sum Greater Than x

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer  **x** and an array of integers,  **arr[]**. Find the length of the smallest subarray whose sum is strictly greater than  **x**.

If no such subarray exists, return  **0**.

 **Examples:** 

```
Input: x = 51, arr[] = [1, 4, 45, 6, 0, 19]
Output: 3
Explanation: The smallest subarray with a sum greater than 51 is [4, 45, 6], whose sum is 55 and length is 3.
```

```
Input: x = 100, arr[] = [1, 10, 5, 2, 7]
Output: 0
Explanation: No subarray has a sum greater than 100. Hence, the answer is 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T14:33:44.787Z  

```java
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int min = Integer.MAX_VALUE;
        int left = 0, sum = 0;
        
        for(int right=0; right < arr.length; right++){
            sum += arr[right];
            
            while(sum > x){
                min = Math.min(min, right-left+1);
                sum -= arr[left++];
            }
        }
        
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1)