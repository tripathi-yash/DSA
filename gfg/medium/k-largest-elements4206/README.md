# k Largest Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of positive integers and an integer **k**, find and return k largest elements in decreasing order. 

 **Examples:** 

```
Input: arr[] = [12, 5, 787, 1, 23], k = 2
Output: [787, 23]
Explanation: 1st largest element in the array is 787 and second largest is 23.

``` ```
Input: arr[] = [1, 23, 12, 9, 30, 2, 50], k = 3 
Output: [50, 30, 23]
Explanation: Three Largest elements in the array are 50, 30 and 23.

``` ```
Input: arr[] = [12, 23], k = 1
Output: [23]
Explanation: 1st Largest element in the array is 23.
```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T08:47:07.532Z  

```java
class Solution {
    public ArrayList<Integer> kLargest(int[] arr, int k) {
        // code here
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for(int i=0; i<arr.length; i++){
            
            minHeap.add(arr[i]);
            
            if(minHeap.size() > k){
                minHeap.poll();
            }
            
        }
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int i=0; i<k; i++){
            ans.add(minHeap.poll());
        }
        
        Collections.reverse(ans);
        
        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/k-largest-elements4206/1)