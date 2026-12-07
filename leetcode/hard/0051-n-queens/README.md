# N-Queens

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The  **n-queens**  puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return  *all distinct solutions to the  **n-queens puzzle***. You may return the answer in  **any order**.

Each solution contains a distinct board configuration of the n-queens' placement, where `'Q'` and `'.'` both indicate a queen and an empty space, respectively.

 

Original
Java
 **Example 1:** 

```
Input: n = 4
Output: [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
Explanation: There exist two distinct solutions to the 4-queens puzzle as shown above

```

 **Example 2:** 

```
Input: n = 1
Output: [["Q"]]

```

 

 **Constraints:** 

- 1 <= n <= 9

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.90%)  
**Memory:** 46.1 MB (beats 70.13%)  
**Submitted:** 2026-12-07T11:34:02.845Z  

```java
class Solution {

    public void solve(int row, int n, char[][] board, List<List<String>> ans, boolean[] columns, boolean[] leftDiag, boolean[] rightDiag){

        // base case
        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i=0; i<n; i++) temp.add(new String(board[i]));
            ans.add(temp);
            return;
        }

        for(int col=0; col<n; col++){
            
            if( columns[col] || leftDiag[row+col] || rightDiag[row-col+n-1]) continue;

            board[row][col] = 'Q';
            columns[col] = true;
            rightDiag[row-col+n-1] = true;
            leftDiag[row+col] = true;

            solve(row+1,n,board,ans,columns,leftDiag,rightDiag);

            board[row][col] = '.';
            columns[col] = false;
            rightDiag[row-col+n-1] = false;
            leftDiag[row+col] = false;
        }
    }

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        List<List<String>> ans = new ArrayList<>();
        // create an empty board

        boolean[] columns = new boolean[n];
        boolean[] rightDiag = new boolean[2*n-1];
        boolean[] leftDiag = new boolean[2*n-1];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j] = '.';
            }
        }

        solve(0, n , board , ans, columns,leftDiag,rightDiag);

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/n-queens/)