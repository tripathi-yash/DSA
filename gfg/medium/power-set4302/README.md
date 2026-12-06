# All Subsequences of String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, generate all possible subsequences of the string (including the empty subsequence) and return them in lexicographical order.

A subsequence is obtained by deleting zero or more characters from the string without changing the relative order of the remaining characters.

 **Examples:** 

```
Input : s = "abc"
Output: ["", "a", "ab", "abc", "ac", "b", "bc", "c"]
Explanation: There are a total of 8 non-empty subsequences for the given string. 
```

```
Input: s = "aa"
Output: ["", "a", "a", "aa"]
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T07:59:03.795Z  

```java
class Solution {
    
    public void solve(char[] str, int idx,StringBuilder curr, List<String> ans){
        
        if(idx == str.length){
            ans.add(curr.toString());
            return;
        }
            
        curr.append(str[idx]);
        solve(str,idx+1,curr,ans);
        curr.deleteCharAt(curr.length()-1);
        solve(str,idx+1,curr,ans);
            
    }
    public List<String> powerSet(String s) {
        // Code here
        char[] str = s.toCharArray();
        
        List<String> ans = new ArrayList<>();
        
        solve(str, 0, new StringBuilder(), ans);
        
        Collections.sort(ans);
        
        return ans;
     }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/power-set4302/1)