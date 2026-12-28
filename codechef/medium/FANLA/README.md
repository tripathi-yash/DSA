# FANLA

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### First and Last

Chef has an array $A$ of $N$ integers. For each **distinct value** in the array, he finds the distance between its first and last occurrence.

The distance between positions $i$ and $j$ is $|i-j|$. A value that occurs only once contributes $0$.

Find the **sum of these distances** over all distinct values in $A$.

### Input Format
- The first line contains an integer $N$, the length of the array.
- The second line contains $N$ space-separated integers integers $A_1,A_2,\ldots,A_N$.
### Output Format

Print a single integer — the sum of the distances between the first and last occurrence of each distinct value.

### Constraints
- $1 \le N \le 2\times10^5$
- $1 \le A_i \le 10^9$
### Sample 1:
Input
Output
```
5
1 2 3 3 2
```
```
4
```
### Explanation:

Using $1$-based positions, value $1$ contributes $0$, value $2$ contributes $5-2=3$, and value $3$ contributes $4-3=1$. Their sum is $4$.

### Sample 2:
Input
Output
```
6
5 5 5 5 5 5
```
```
5
```
### Explanation:

The only distinct value is $5$. Its first and last occurrences are at positions $1$ and $6$, so the answer is $6-1=5$.

## Solution

**Language:** Java  
**Runtime:** 0.65 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T15:42:05.707Z  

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
		
	
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i=0; i<n; i++){
		    arr[i] = sc.nextInt();
		}
		
		HashMap<Integer, int[]> tracker = new HashMap<>();
		
		for(int i=0; i<n; i++){
		    
		    if(!tracker.containsKey(arr[i])){
		        int[] temp = new int[2];
		        temp[0] = temp[1] = i;
		        tracker.put(arr[i],temp);
		    }
		    else{
		        int[] temp = tracker.get(arr[i]);
		        temp[1] = i;
		    }
		}
		
		long sum = 0;
		for(int[] val : tracker.values()){
		    sum += Math.abs(val[0]-val[1]);
		}
	    
	    System.out.println(sum);
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FANLA)