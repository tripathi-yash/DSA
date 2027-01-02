# Find All Anagrams in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings `s` and `p`, return an array of all the start indices of `p`'s anagrams in `s`. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".

```

 **Example 2:** 

```
Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".

```

 

 **Constraints:** 

- `1 <= s.length, p.length <= 3 * 104`
- `s` and `p` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 54 ms (beats 25.27%)  
**Memory:** 47.4 MB (beats 12.03%)  
**Submitted:** 2027-01-02T08:06:30.514Z  

```java
class Solution {

    private static boolean isFreqEqual(Map<Character, Integer> mapS, Map<Character, Integer> mapP ){

        for(Map.Entry<Character, Integer> entry : mapP.entrySet()){
            if(!Objects.equals(mapS.get(entry.getKey()), entry.getValue())){ // prevents objects caching
                return false;
            }
        }

        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        
        List<Integer> ans = new ArrayList<>();
        if(s.length() < p.length()) return ans; // edge case

        Map<Character, Integer> mapP = new HashMap<>();
        for(char ch : p.toCharArray()){
            mapP.put(ch, mapP.getOrDefault(ch,0)+1);
        }

        int leftOffset=0;
        int k = p.length();


        Map<Character, Integer> mapS = new HashMap<>();
        for(int i=0; i<k; i++){
            char ch= s.charAt(i);
            mapS.put(ch, mapS.getOrDefault(ch,0)+1);
        }

        if(isFreqEqual(mapS, mapP)) ans.add(leftOffset);

        for(int right = k; right<s.length(); right++){

            char toAdd= s.charAt(right);
            char toRemove = s.charAt(leftOffset);

            mapS.put(toAdd, mapS.getOrDefault(toAdd,0)+1);
            mapS.put(toRemove, mapS.getOrDefault(toRemove,0)-1);

            leftOffset += 1; // next offset

            if(isFreqEqual(mapS, mapP)) ans.add(leftOffset); 

        }

        return ans;
    }
}
        
```

---

[View on LeetCode](https://leetcode.com/problems/find-all-anagrams-in-a-string/)