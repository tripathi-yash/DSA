# Count Negative Numbers in a Sorted Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a `m x n` matrix `grid` which is sorted in non-increasing order both row-wise and column-wise, return *the number of **negative** numbers in* `grid`.

 

Original
Java
 **Example 1:** 

```
Input: grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
Output: 8
Explanation: There are 8 negatives number in the matrix.

```

 **Example 2:** 

```
Input: grid = [[3,2],[1,0]]
Output: 0

```

 

 **Constraints:** 

- `m == grid.length`
- `n == grid[i].length`
- `1 <= m, n <= 100`
- `-100 <= grid[i][j] <= 100`

 

 **Follow up:** Could you find an `O(n + m)` solution?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 29.60%)  
**Memory:** 46.6 MB (beats 26.76%)  
**Submitted:** 2026-12-25T18:53:40.665Z  

```java
class Solution {
    public int countNegatives(int[][] grid) {
        
        int count = 0, m=grid.length, n=grid[0].length;
        
        for(int i=0; i<m*n; i++){
            if(grid[i/n][i%n]<0)count++;
        }

        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/)