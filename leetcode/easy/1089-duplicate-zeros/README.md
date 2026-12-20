# Duplicate Zeros

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a fixed-length integer array `arr`, duplicate each occurrence of zero, shifting the remaining elements to the right.

 **Note** that elements beyond the length of the original array are not written. Do the above modifications to the input array in place and do not return anything.

 

Original
Java
 **Example 1:** 

```
Input: arr = [1,0,2,3,0,4,5,0]
Output: [1,0,0,2,3,0,0,4]
Explanation: After calling your function, the input array is modified to: [1,0,0,2,3,0,0,4]

```

 **Example 2:** 

```
Input: arr = [1,2,3]
Output: [1,2,3]
Explanation: After calling your function, the input array is modified to: [1,2,3]

```

 

 **Constraints:** 

- `1 <= arr.length <= 104`
- `0 <= arr[i] <= 9`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.18%)  
**Memory:** 46.5 MB (beats 39.22%)  
**Submitted:** 2026-12-20T20:11:43.052Z  

```java
class Solution {
    public void duplicateZeros(int[] arr) {
        
        int n = arr.length, i=0,k=0;
        int[] temp = new int[n];

        while(i<n){
            if(arr[k] == 0){
                temp[i++] = 0;
                if(i<n) temp[i++] = 0;
            }else{
                temp[i++] = arr[k];
            }
            k++;
        }

        for(int j=0; j<n; j++){
            arr[j] = temp[j]; 
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/duplicate-zeros/)