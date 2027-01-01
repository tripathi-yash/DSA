# Top K Frequent Words

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of strings `words` and an integer `k`, return *the* `k` *most frequent strings*.

Return the answer **sorted** by **the frequency** from highest to lowest. Sort the words with the same frequency by their **lexicographical order**.

 

Original
Java
 **Example 1:** 

```
Input: words = ["i","love","leetcode","i","love","coding"], k = 2
Output: ["i","love"]
Explanation: "i" and "love" are the two most frequent words.
Note that "i" comes before "love" due to a lower alphabetical order.

```

 **Example 2:** 

```
Input: words = ["the","day","is","sunny","the","the","the","sunny","is","is"], k = 4
Output: ["the","is","sunny","day"]
Explanation: "the", "is", "sunny" and "day" are the four most frequent words, with the number of occurrence being 4, 3, 2 and 1 respectively.

```

 

 **Constraints:** 

- `1 <= words.length <= 500`
- `1 <= words[i].length <= 10`
- `words[i]` consists of lowercase English letters.
- `k` is in the range `[1, The number of **unique** words[i]]`

 

 **Follow-up:** Could you solve it in `O(n log(k))` time and `O(n)` extra space?

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 92.19%)  
**Memory:** 46.7 MB (beats 7.05%)  
**Submitted:** 2027-01-01T10:57:19.794Z  

```java
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        
        int n = words.length;
        HashMap<String, Integer> map = new HashMap<>();

        for(String x: words){
            map.put(x, map.getOrDefault(x,0)+1);
        }

        PriorityQueue<Map.Entry<String,Integer>> minHeap = new PriorityQueue<>( // sorts by value in minHeap (asc)
            (a,b) -> a.getValue().equals(b.getValue()) // checks the value 
            ? b.getKey().compareTo(a.getKey()) // if equal -> sort alpha's (asc)
            : a.getValue() - b.getValue() // else puts smallest freq first to be polled first
        );

        for(Map.Entry<String,Integer> entry: map.entrySet()){

            minHeap.add(entry);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        List<String> ans = new ArrayList<>();
        while(minHeap.size() > 0){
            ans.add(minHeap.poll().getKey());
        }

        Collections.reverse(ans);
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/top-k-frequent-words/)