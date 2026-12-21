# Shortest Distance to a Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` and a character `c` that occurs in `s`, return *an array of integers* `answer` *where* `answer.length == s.length` *and* `answer[i]` *is the **distance** from index* `i` *to the **closest** occurrence of character* `c` *in* `s`.

The **distance** between two indices `i` and `j` is `abs(i - j)`, where `abs` is the absolute value function.

 

Original
Java
 **Example 1:** 

```
Input: s = "loveleetcode", c = "e"
Output: [3,2,1,0,1,0,0,1,2,2,1,0]
Explanation: The character 'e' appears at indices 3, 5, 6, and 11 (0-indexed).
The closest occurrence of 'e' for index 0 is at index 3, so the distance is abs(0 - 3) = 3.
The closest occurrence of 'e' for index 1 is at index 3, so the distance is abs(1 - 3) = 2.
For index 4, there is a tie between the 'e' at index 3 and the 'e' at index 5, but the distance is still the same: abs(4 - 3) == abs(4 - 5) = 1.
The closest occurrence of 'e' for index 8 is at index 6, so the distance is abs(8 - 6) = 2.

```

 **Example 2:** 

```
Input: s = "aaab", c = "b"
Output: [3,2,1,0]

```

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `s[i]` and `c` are lowercase English letters.
- It is guaranteed that `c` occurs at least once in `s`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 43.6 MB (beats 46.00%)  
**Submitted:** 2026-12-21T06:11:13.924Z  

```java
class Solution {
    public int[] shortestToChar(String s, char c) {
        
        int lastIdx = -1, left = 0;
        int[] ans = new int[s.length()];

        for(int right=0; right<s.length(); right++){

            if(s.charAt(right) == c){
                while(left<=right){
                    if(lastIdx >=0){
                        ans[left] = Math.min(right-left,left-lastIdx);
                    }
                    else{
                        ans[left] = right-left;
                    }
                    left++;
                }
                lastIdx = right;
            }
        }

        while(left < s.length()){
            ans[left] = left-lastIdx;
            left++;
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/shortest-distance-to-a-character/)