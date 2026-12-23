# Add to Array-Form of Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

The **array-form** of an integer `num` is an array representing its digits in left to right order.

- For example, for `num = 1321`, the array form is `[1,3,2,1]`.

Given `num`, the **array-form** of an integer, and an integer `k`, return *the **array-form** of the integer* `num + k`.

 

Original
Java
 **Example 1:** 

```
Input: num = [1,2,0,0], k = 34
Output: [1,2,3,4]
Explanation: 1200 + 34 = 1234

```

 **Example 2:** 

```
Input: num = [2,7,4], k = 181
Output: [4,5,5]
Explanation: 274 + 181 = 455

```

 **Example 3:** 

```
Input: num = [2,1,5], k = 806
Output: [1,0,2,1]
Explanation: 215 + 806 = 1021

```

 

 **Constraints:** 

- `1 <= num.length <= 104`
- `0 <= num[i] <= 9`
- `num` does not contain any leading zeros except for the zero itself.
- `1 <= k <= 104`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 87.44%)  
**Memory:** 46.9 MB (beats 86.91%)  
**Submitted:** 2026-12-23T10:31:03.473Z  

```java
class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        
        int n = num.length;
        int carry = 0, i=n-1;

        int kLen = Integer.toString(k).length();
        int maxLen = (kLen>n)?kLen+1:n+1;
        int[] add = new int[maxLen];
        int idx = maxLen-1;
        
        while(i>=0 || k!=0 || carry > 0){

            int dig = (i>=0)?num[i]:0;
            int currVal = dig + (k%10) + carry;

            carry = currVal / 10;
            add[idx] = currVal % 10;
    
            k /= 10;
            i--;
            idx--;
        }


        List<Integer> res = new ArrayList<>();
        int start = (idx < 0 ? 0 : 1);

        for(int j=start; j<maxLen; j++){
            res.add(add[j]);
        }

        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/add-to-array-form-of-integer/)