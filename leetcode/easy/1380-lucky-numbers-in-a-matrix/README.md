# Lucky Numbers in a Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an `m x n` matrix of **distinct** numbers, return *all **lucky numbers** in the matrix in **any** order*.

A **lucky number** is an element of the matrix such that it is the minimum element in its row and maximum in its column.

 

Original
Python3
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

**Language:** Python  
**Runtime:** 5 ms (beats 40.21%)  
**Memory:** 19.3 MB (beats 93.98%)  
**Submitted:** 2026-12-26T09:53:04.734Z  

```py
class Solution:
    def luckyNumbers(self, matrix: list[list[int]]) -> list[int]:
        
        m = len(matrix)
        n = len(matrix[0])

        max_row_min = -float('inf')
        for i in range(m):
            row_min = float('inf')
            for j in range(n):
                row_min = min(row_min, matrix[i][j])
            max_row_min = max(max_row_min,row_min)

        min_col_max = float('inf')
        for i in range(n):
            col_max = -float('inf')
            for j in range(m):
                col_max = max(col_max, matrix[j][i])
            min_col_max = min(min_col_max,col_max)

        ans = []
        if max_row_min == min_col_max:
            ans.append(max_row_min)

        return ans

```

---

[View on LeetCode](https://leetcode.com/problems/lucky-numbers-in-a-matrix/)