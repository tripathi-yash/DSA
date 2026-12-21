# VOWUN

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Vowel Partition

You are given a string $S$ of length $N$, consisting of lowercase English letters, and an integer $K$.

Divide $S$ into **one or more non-empty contiguous substrings** such that **each substring contains exactly $K$ vowels**. Every character of $S$ must belong to **exactly one** substring, and the **original order** of the characters must be preserved.

Two partitions are considered **different** if they differ in **at least one cut position**. A partition with **no cuts** (the whole string as one substring) is also a valid partition if it satisfies the rule.

Find the **total number of valid partitions**. Since the answer can be large, print it **modulo $10^9 + 7$**.

The vowels are **`a`, `e`, `i`, `o` and `u`**.

### Input Format
- The first line contains an integer $T$: the number of test cases.
- Each test case consists of two lines:
- The first line contains two space-separated integers $N$ and $K$: the length of the string and the required number of vowels in each substring.
- The second line contains the string $S$.
### Output Format

For each test case, print on a **separate line** the number of valid partitions **modulo $10^9 + 7$**.

### Constraints
- $1 \le T \le 10^{4}$
- $1 \le N \le 10^{6}$
- $1 \le K \le N$
- $|S| = N$
- $S$ consists only of lowercase English letters.
- $S$ contains **at least one vowel**, and the **total number of vowels is divisible by $K$**.
- The sum of $N$ over all test cases does not exceed $10^{6}$.
### Sample 1:
Input
Output
```
5
5 1
apple
6 2
aebcio
5 2
hello
7 1
abecidu
5 1
bbabb
```
```
4
3
1
8
1
```
### Explanation:
- **Test case 1:** `apple` has two vowels, `a` and `e`. The four ways to give each substring exactly one vowel are `a | pple`, `ap | ple`, `app | le` and `appl | e`. The answer is **$4$**.
- **Test case 2:** `aebcio` has four vowels. The three ways to give each substring exactly two vowels are `ae | bcio`, `aeb | cio` and `aebc | io`. The answer is **$3$**.
- **Test case 3:** `hello` has exactly two vowels, `e` and `o`, so the only valid partition is the whole string. The answer is **$1$**.

## Solution

**Language:** Java  
**Runtime:** 0.60 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T15:46:26.184Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static int serve(int x, int y){
        return x * y;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int t = 0;
		int n = 0;
		int k = 0;
		String s = "";
		
		if(sc.hasNextInt()){
		    t = sc.nextInt();
		}
		
		while(t-- > 0){
		    
    	    n = sc.nextInt();
    	    k = sc.nextInt();
    		sc.nextLine();
    		s = sc.nextLine();
    		
    		List<Integer> vowels = new ArrayList<>();
    		
    		for(int i=0; i<s.length(); i++){
    		    if( s.charAt(i) == 'a' || s.charAt(i) == 'e' ||
        		    s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u')
        		    {
    		            vowels.add(i);
    		        }
    		}
    		
    		long ans = 1;
    		for(int j=k; j<vowels.size(); j+=k){
    		    
    		    int cuts = vowels.get(j) - vowels.get(j-1);
    		    ans = ((ans * cuts) % 1000000007);
    		}
    		
    		System.out.println(ans);
        
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/VOWUN)