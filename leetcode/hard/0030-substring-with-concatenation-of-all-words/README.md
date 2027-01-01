# Substring with Concatenation of All Words

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a string `s` and an array of strings `words`. All the strings of `words` are of **the same length**.

A **concatenated string** is a string that exactly contains all the strings of any permutation of `words` concatenated.

- For example, if `words = ["ab","cd","ef"]`, then `"abcdef"`, `"abefcd"`, `"cdabef"`, `"cdefab"`, `"efabcd"`, and `"efcdab"` are all concatenated strings. `"acdbef"` is not a concatenated string because it is not the concatenation of any permutation of `words`.

Return an array of *the starting indices* of all the concatenated substrings in `s`. You can return the answer in **any order**.

 

Original
Python3
 **Example 1:** 

 **Input:** s = "barfoothefoobarman", words = ["foo","bar"]

 **Output:** [0,9]

 **Explanation:** 

The substring starting at 0 is `"barfoo"`. It is the concatenation of `["bar","foo"]` which is a permutation of `words`. The substring starting at 9 is `"foobar"`. It is the concatenation of `["foo","bar"]` which is a permutation of `words`.

 **Example 2:** 

 **Input:** s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]

 **Output:** []

 **Explanation:** 

There is no concatenated substring.

 **Example 3:** 

 **Input:** s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]

 **Output:** [6,9,12]

 **Explanation:** 

The substring starting at 6 is `"foobarthe"`. It is the concatenation of `["foo","bar","the"]`. The substring starting at 9 is `"barthefoo"`. It is the concatenation of `["bar","the","foo"]`. The substring starting at 12 is `"thefoobar"`. It is the concatenation of `["the","foo","bar"]`.

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `1 <= words.length <= 5000`
- `1 <= words[i].length <= 30`
- `s` and `words[i]` consist of lowercase English letters.

## Solution

**Language:** Python  
**Runtime:** 6252 ms (beats 14.32%)  
**Memory:** 20.1 MB (beats 6.12%)  
**Submitted:** 2027-01-01T20:42:05.746Z  

```py
class Solution:

    def is_freq_Equal(self, map_S : dict , map_W : dict) -> bool:

        if(len(map_S) != len(map_W)):
            return False

        for k,v in map_W.items():
            if(map_S.get(k) != v):
                return False

        return True  

    def findSubstring(self, s: str, words: List[str]) -> List[int]:
        
        word_len = len(words[0])
        total_words = len(words)
        n =  total_words * word_len

        map_W = {}
        for word in words:
                map_W[word] = map_W.get(word,0)+1

        ans = []
        for left_offset in range(0,len(s)-n+1):
            map_S = {}

            # createa a window of n from starting left_offset
            for right in range(left_offset, left_offset+n, word_len): 
                w = s[right : right+word_len] # makes a word of word_len
                
                if(w not in map_W):
                    break
                map_S[w] = map_S.get(w,0)+1

            if(self.is_freq_Equal(map_S,map_W)):
                ans.append(left_offset)

        return ans





```

---

[View on LeetCode](https://leetcode.com/problems/substring-with-concatenation-of-all-words/)