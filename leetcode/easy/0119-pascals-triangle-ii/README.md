# Pascal's Triangle II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `rowIndex`, return the `rowIndexth` (**0-indexed**) row of the **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it as shown:

 

Original
Java
 **Example 1:** 

```
Input: rowIndex = 3
Output: [1,3,3,1]

```

 **Example 2:** 

```
Input: rowIndex = 0
Output: [1]

```

 **Example 3:** 

```
Input: rowIndex = 1
Output: [1,1]

```

 

 **Constraints:** 

- `0 <= rowIndex <= 33`

 

 **Follow up:** Could you optimize your algorithm to use only `O(rowIndex)` extra space?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 71.62%)  
**Memory:** 41.9 MB (beats 80.09%)  
**Submitted:** 2026-12-22T09:28:10.494Z  

```java
class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        List<Integer> lastRow = new ArrayList<>();

        for(int i=0; i<34; i++){

            List<Integer> newList = new ArrayList<>();
            newList.add(1);

            for(int j=1; j<i; j++){
                newList.add(lastRow.get(j-1) + lastRow.get(j));
            }


            if(i>0) newList.add(1);
            lastRow = newList;
            
            if(i==rowIndex) break;
        }

        return lastRow;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/pascals-triangle-ii/)