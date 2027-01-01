# Zigzag Conversion

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

The string `"PAYPALISHIRING"` is written in a zigzag pattern on a given number of rows like this: (you may want to display this pattern in a fixed font for better legibility)

```
P A   H N
A P L S I I G
Y I   R

```

And then read line by line: `"PAHNAPLSIIGYIR"`

Write the code that will take a string and make this conversion given a number of rows:

```
string convert(string s, int numRows);

```

 

Original
Java
 **Example 1:** 

```
Input: s = "PAYPALISHIRING", numRows = 3
Output: "PAHNAPLSIIGYIR"

```

 **Example 2:** 

```
Input: s = "PAYPALISHIRING", numRows = 4
Output: "PINALSIGYAHRPI"
Explanation:
P I    N
A L S I G
Y A H R
P I

```

 **Example 3:** 

```
Input: s = "A", numRows = 1
Output: "A"

```

 

 **Constraints:** 

- `1 <= s.length <= 1000`
- `s` consists of English letters (lower-case and upper-case), `','` and `'.'`.
- `1 <= numRows <= 1000`

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 80.77%)  
**Memory:** 46.3 MB (beats 25.72%)  
**Submitted:** 2027-01-01T16:44:40.159Z  

```java
class Solution {
    public String convert(String s, int numRows) {

        if(numRows == 1 || s.length() == 1) return s;

        StringBuilder[] pattern = new StringBuilder[numRows];

        for(int row=0; row<numRows; row++){
            pattern[row] = new StringBuilder(); // each sb[] per row
        }

        // initially set -dirrection to avoid trapping in  unwanted direction reverse(line 19) as currRow==0 ini.
        int currRow=0, direction=-1; 

        for(char c : s.toCharArray()){

            pattern[currRow].append(c);

            // switch directions when we hit top(0) or bottom(numRows)
            if(currRow == 0 || currRow == numRows -1) direction = -direction; 

            currRow += direction;
        }

        StringBuilder ans = new StringBuilder();
        for(StringBuilder sb : pattern){
            ans.append(sb);
        }

        return ans.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/zigzag-conversion/)