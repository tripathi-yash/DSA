# Check If N and Its Double Exist

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `arr` of integers, check if there exist two indices `i` and `j` such that :

- `i != j`
- `0 <= i, j < arr.length`
- `arr[i] == 2 * arr[j]`

 

Original
Java
 **Example 1:** 

```
Input: arr = [10,2,5,3]
Output: true
Explanation: For i = 0 and j = 2, arr[i] == 10 == 2 *5 == 2* arr[j]

```

 **Example 2:** 

```
Input: arr = [3,1,7,11]
Output: false
Explanation: There is no i and j that satisfy the conditions.

```

 

 **Constraints:** 

- `2 <= arr.length <= 500`
- `-103 <= arr[i] <= 103`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 97.83%)  
**Memory:** 44.2 MB (beats 57.11%)  
**Submitted:** 2026-12-18T15:38:06.389Z  

```java
class Solution {
    public boolean checkIfExist(int[] arr) {
        
        HashSet<Integer> seen = new HashSet<>();

        for(int i=0; i<arr.length; i++){
            if(seen.contains(arr[i] * 2) || (arr[i] % 2 == 0 && seen.contains(arr[i] / 2))){
                return true;
            }
            seen.add(arr[i]);
        }

        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-n-and-its-double-exist/)