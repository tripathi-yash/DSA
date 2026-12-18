# Overlapping Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of intervals **arr[][]**, where **arr[i]** =  **[starti, endi]** i.e., starti ≤ endi, represents the start and end points of the ith interval, merge all overlapping intervals and return the resulting array of non-overlapping intervals. **Note:** Two intervals [a, b] and [c, d] such that a ≤ c, are considered overlapping if  c ≤ b.

 **Examples:** 

```
Input: arr[][] = [[1, 3], [2, 4], [6, 8], [9, 10]]
Output: [[1, 4], [6, 8], [9, 10]]
Explanation: In the given intervals we have only two overlapping intervals here, [1, 3] and [2, 4] which on merging will become [1, 4]. Therefore we will return [[1, 4], [6, 8], [9, 10]].

``` ```
Input: arr[][] = [[6, 8], [1, 9], [2, 4], [4, 7]]
Output: [[1, 9]]
Explanation: In the given intervals all the intervals overlap with the interval [1, 9]. Therefore we will return [1, 9].

```

## Solution

**Language:** Java  
**Runtime:** 0.6 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T14:12:40.783Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        int n = arr.length;
        
        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));
        
        for(int i=0; i<n; i++){
            int start = arr[i][0];
            int end = arr[i][1];
            
            if(!ans.isEmpty() && ans.get(ans.size()-1).get(1) >= end){
                continue;
            }
            
            for(int j=i+1; j<n; j++){
                if(end >= arr[j][0]){
                    end = Math.max(end, arr[j][1]);
                }
                else {
                    break;
                }
            }
            
            ans.add(new ArrayList<>(Arrays.asList(start, end)));
        }
        
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/overlapping-intervals--170633/1)