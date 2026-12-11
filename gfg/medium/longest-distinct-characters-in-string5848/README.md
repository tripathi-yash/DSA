# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

```

```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

```

```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T15:17:38.284Z  

```java
class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        int maxi = 1, left = 0;
        boolean[] visited = new boolean[26];
        char[] ch = s.toCharArray();
        
        for(int right=0; right<ch.length; right++){
            
            while(visited[ch[right] - 'a']) {
                visited[ch[left] - 'a'] = false;
                left++;
            }
            
            visited[ch[right] - 'a'] = true;
            maxi = Math.max(maxi, right-left+1);
        }
        
        return maxi;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)