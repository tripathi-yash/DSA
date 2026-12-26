# Lucky Numbers in a Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an `m x n` matrix of **distinct** numbers, return *all **lucky numbers** in the matrix in **any** order*.

A **lucky number** is an element of the matrix such that it is the minimum element in its row and maximum in its column.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[3,7,8],[9,11,13],[15,16,17]]
Output: [15]
Explanation: 15 is the only lucky number since it is the minimum in its row and the maximum in its column.

```

 **Example 2:** 

```
Input: matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
Output: [12]
Explanation: 12 is the only lucky number since it is the minimum in its row and the maximum in its column.

```

 **Example 3:** 

```
Input: matrix = [[7,8],[1,2]]
Output: [7]
Explanation: 7 is the only lucky number since it is the minimum in its row and the maximum in its column.

```

 

 **Constraints:** 

- `m == mat.length`
- `n == mat[i].length`
- `1 <= n, m <= 50`
- `1 <= matrix[i][j] <= 105`.
- All elements in the matrix are distinct.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 29.39%)  
**Memory:** 46.1 MB (beats 96.06%)  
**Submitted:** 2026-12-26T09:41:13.330Z  

```java
class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        
        List<Integer> minRow = new ArrayList<>();
        List<Integer> minCol = new ArrayList<>();

        for(int i=0; i<matrix.length; i++){
                int min = Integer.MAX_VALUE; 
           for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] < min) {
                    min = matrix[i][j];
                }
           } 
           minRow.add(min);
        }

        for(int i=0; i<matrix[0].length; i++){
            int max = Integer.MIN_VALUE; 
           for(int j=0; j<matrix.length; j++){
                if(matrix[j][i] > max) {
                    max = matrix[j][i];
                }
           } 
           minCol.add(max);
        }

        List<Integer> ans = new ArrayList<>();

        outer:
        for(int val : minRow){
            for(int val2 : minCol){
                if(val == val2) {
                    ans.add(val);
                    break outer;
                }
            }
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/lucky-numbers-in-a-matrix/)