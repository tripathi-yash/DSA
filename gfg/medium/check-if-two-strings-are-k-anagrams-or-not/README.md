# k-Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings  **s1**  and  **s2**  consisting of lowercase English alphabets, and an integer value  **k**, return  **true**  if two strings are k-anagrams of each other. Otherwise, return  **false**.

Two strings are called k-anagrams if both of the below conditions are true.

- Both have same number of characters.
- Two strings can become anagram by changing at most k characters in a string.

 **Example:** 

```
Input: s1 = "fodr", s2 = "gork", k = 2
Output: true
Explanation: We can change 'f' -> 'g' and 'd' -> 'k' in s1.
```

```
Input: s1 = "geeks", s2 = "eggkf", k = 1
Output: false
Explanation: We can update or modify only 1 value but there is a need of modifying 2 characters i.e. 'g' and 'f' in s2.
```

```
Input: s1 = "adb", s2 = "fdab", k = 2
Output: false
Explanation: Both the strings have different numbers of characters.
```

 **Constraints:** 
1 ≤ s1.size(), s2.size() ≤ 105
1 ≤ k ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T05:20:53.637Z  

```java
class Solution {
    public boolean areKAnagrams(String s1, String s2, int k) {
        // code here
        int[] freqMap1 = new int[26];
        int[] freqMap2 = new int[26];
        
        
        if(s1.length() != s2.length()) return false;
        
        for(int i=0; i<s1.length(); i++){
            freqMap1[s1.charAt(i) - 'a']++;
            freqMap2[s2.charAt(i) - 'a']++;
            
        }
        
        int count = 0;
        
        for(int i=0; i<26; i++){
            
            if(freqMap1[i] > freqMap2[i])
            count += Math.abs(freqMap1[i] - freqMap2[i]) ;
            
            if(count > k) return false;
        }
        
        return true;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-two-strings-are-k-anagrams-or-not/1)