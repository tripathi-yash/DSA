# Nearly Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array arr[], where each element is at most k positions away from its correct position in the sorted order. Your task is to restore the sorted order of arr[] by rearranging the elements in place.

 **Examples:** 

```
Input: arr[] = [2, 3, 1, 4], k = 2
Output: [1, 2, 3, 4]
Explanation: All elements are at most k = 2 positions away from their correct positions.
Element 1 moves from index 2 to 0
Element 2 moves from index 0 to 1
Element 3 moves from index 1 to 2
Element 4 stays at index 3
``` ```
Input: arr[]= [7, 9, 14], k = 1
Output: [7, 9, 14]
Explanation: All elements are already stored in the sorted order.
```

## Solution

**Language:** Java  
**Runtime:** 0.83 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T09:39:54.507Z  

```java
class Solution {
    public void nearlySorted(int[] arr, int k) {
        // code here
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        int n = arr.length;
        
        for(int i=0; i<k; i++) minHeap.add(arr[i]);
        
        int x=0; 
        for(int j=k; j<n; j++){
            
            minHeap.add(arr[j]);
            arr[x++] = minHeap.peek();
            minHeap.poll();
        }
        
        while(minHeap.size() > 0){
            arr[x++] = minHeap.poll();
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nearly-sorted-1587115620/1)