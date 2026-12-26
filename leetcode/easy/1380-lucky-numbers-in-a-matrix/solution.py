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
