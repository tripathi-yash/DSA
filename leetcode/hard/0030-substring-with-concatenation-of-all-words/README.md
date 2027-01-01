# Substring with Concatenation of All Words

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a string `s` and an array of strings `words`. All the strings of `words` are of **the same length**.

A **concatenated string** is a string that exactly contains all the strings of any permutation of `words` concatenated.

- For example, if `words = ["ab","cd","ef"]`, then `"abcdef"`, `"abefcd"`, `"cdabef"`, `"cdefab"`, `"efabcd"`, and `"efcdab"` are all concatenated strings. `"acdbef"` is not a concatenated string because it is not the concatenation of any permutation of `words`.

Return an array of *the starting indices* of all the concatenated substrings in `s`. You can return the answer in **any order**.

 

Original
Java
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

**Language:** Java  
**Runtime:** 20 ms (beats 7.93%)  
**Memory:** 47.3 MB (beats 6.29%)  
**Submitted:** 2027-01-01T21:56:43.896Z  

```java
class Solution {

    private static boolean isFreqEqual(Map<String, Integer> mapW, Map<String, Integer> mapS){

        for(Map.Entry<String, Integer> entry: mapW.entrySet()){
            if(!entry.getValue().equals(mapS.get(entry.getKey()))){
                return false;
            }
        }

        return true;
    }

    public List<Integer> findSubstring(String s, String[] words) {
        
        Map<String, Integer> mapW = new HashMap<>();
        int wordLen = words[0].length();
        int wordSize = words.length;

        int window =  wordSize * wordLen;

        for(String w : words){
            mapW.put(w, mapW.getOrDefault(w,0)+1);
        }
        
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<wordLen; i++){

            Map<String, Integer> mapS = new HashMap<>();
            int leftOffset = i;

            for(int right=i; right<s.length()-wordLen+1; right+=wordLen){
                
                String currWord = s.substring(right,right+wordLen);
                mapS.put(currWord, mapS.getOrDefault(currWord,0)+1);

                if(right-leftOffset + wordLen > window){
                    String leftWord = s.substring(leftOffset,leftOffset+wordLen);
                    mapS.put(leftWord, mapS.get(leftWord) - 1);
                    leftOffset += wordLen;
                }

                if (right-leftOffset + wordLen == window){
                    if(isFreqEqual(mapW, mapS)){
                        ans.add(leftOffset);
                    }
                }
            }
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/substring-with-concatenation-of-all-words/)