# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

 

Original
Java
 **Example 1:** 

```
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]

```

 **Example 2:** 

```
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is a printable ascii character.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 11.40%)  
**Memory:** 50.9 MB (beats 5.70%)  
**Submitted:** 2027-01-01T15:08:52.662Z  

```java
class Solution {
    public void reverseString(char[] s) {
        StringBuilder sb = new StringBuilder(new String(s));
        sb = sb.reverse();
        String str = sb.toString();
        
        for(int i=0; i<str.length(); i++){
            s[i] = str.charAt(i);
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-string/)