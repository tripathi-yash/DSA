# Kadane's Algorithm

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array **arr[].** You need to find the maximum sum of a subarray (containing at least one element) in the array **arr[]**.

 **Examples:** 

```
Input: arr[] = [2, 3, -8, 7, -1, 2, 3]
Output: 11
Explanation: The subarray [7, -1, 2, 3] has the largest sum 11.

``` ```
Input: arr[] = [-2, -4]
Output: -2
Explanation: The subarray [-2] has the largest sum -2.
``` ```
Input: arr[] = [5, 4, 1, 7, 8]
Output: 25
Explanation: The subarray [5, 4, 1, 7, 8] has the largest sum 25.
```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T14:55:46.699Z  

```java
class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int currSum = 0, max = Integer.MIN_VALUE;
        
        for(int i=0; i<arr.length; i++){
            
            currSum += arr[i];
            max = Math.max(currSum, max);
            
            if(currSum < 0) currSum = 0;
            
        }
        
        return max;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kadanes-algorithm-1587115620/1)