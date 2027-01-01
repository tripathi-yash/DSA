# Permutation Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The set `[1, 2, 3,..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

- `"123"`
- `"132"`
- `"213"`
- `"231"`
- `"312"`
- `"321"`

Given `n` and `k`, return the `kth` permutation sequence.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 3
Output: "213"

```

 **Example 2:** 

```
Input: n = 4, k = 9
Output: "2314"

```

 **Example 3:** 

```
Input: n = 3, k = 1
Output: "123"

```

 

 **Constraints:** 

- `1 <= n <= 9`
- `1 <= k <= n!`

## Solution

**Language:** Java  
**Runtime:** 446 ms (beats 5.92%)  
**Memory:** 42.7 MB (beats 7.85%)  
**Submitted:** 2027-01-01T18:23:23.862Z  

```java
class Solution {

    private int kthPerm = 0;
    private String getKthPerm(StringBuilder org, StringBuilder curr, int n, int k, boolean[] used){

        // base case 
        if( curr.length()==n){

            if(++kthPerm == k)
                return curr.toString();

            return ""; // if it's not the kth perm then return and conitue with other permutations
        }

        for(int i=0; i<n; i++){

            if(used[i]) 
                continue;

            curr.append(org.charAt(i));
            used[i] = true;

            String res = getKthPerm(org,curr,n,k,used);
            if(!res.isEmpty()) return res; // captures the kthPerm and returns immediately to the parent calls

            curr.deleteCharAt(curr.length()-1);
            used[i] = false;
        }

        // if the current choice is exhuasted return "" to the parrent calls, to continue to next choice
        return ""; 
    }

    public String getPermutation(int n, int k) {
        
        StringBuilder org = new StringBuilder();

        for(int i=1; i<=n; i++) org.append((char)(i+'0'));

        return getKthPerm(org,new StringBuilder(),n,k,new boolean[n]);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)