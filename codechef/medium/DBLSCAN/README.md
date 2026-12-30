# DBLSCAN

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Double Scan

Chef bought $N$ items at a supermarket, numbered from $1$ to $N$. The $i$-th item costs $A_i$ rupees.

At checkout, the cashier accidentally scanned **exactly one** item twice (and every other item once), resulting in a final bill of $X$ rupees.

Determine whether Chef can uniquely identify which item was scanned twice.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input.
- The first line of each test case contains two space-separated integers $N$ and $X$ — the number of items and the final bill.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the costs of the items.
### Output Format

For each test case, output on a new line `YES` if Chef can uniquely determine which item was scanned twice, and `NO` otherwise.

Each letter of `YES` and `NO` may be printed in either uppercase or lowercase. For example, the strings `yes`, `Yes`, `YES`, and `yEs` will all be considered identical.

### Constraints
- $1 \leq T \leq 100$
- $2 \leq N \leq 100$
- $1 \leq A_i \leq 100$
- $1 \leq X \leq 10^5$
- It is guaranteed that $X$ can be obtained by scanning some item twice.
### Sample 1:
Input
Output
```
4
3 24
5 7 5
3 22
5 7 5
4 14
1 2 3 4
2 15
5 5
```
```
YES
NO
YES
NO
```
### Explanation:

 **Test case 1:** The actual total cost of the items is $5 + 7 + 5 = 17$, so the extra amount is $24 - 17 = 7$. Since only item $2$ costs $7$ rupees, Chef knows for sure that item $2$ was scanned twice.

 **Test case 2:** The actual total cost is $5 + 7 + 5 = 17$, so the extra amount is $22 - 17 = 5$. Both item $1$ and item $3$ cost $5$ rupees, so Chef cannot uniquely determine which one was scanned twice.

 **Test case 3:** The actual total cost is $1 + 2 + 3 + 4 = 10$, so the extra amount is $14 - 10 = 4$. Only item $4$ costs $4$ rupees.

 **Test case 4:** The actual total cost is $5 + 5 = 10$, so the extra amount is $15 - 10 = 5$. Either item $1$ or item $2$ could have been scanned twice.

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T15:17:34.526Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0)
		{
		    int n=sc.nextInt();
		    int x=sc.nextInt();
		    int[] a=new int[n];
		    long sum=0;
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		        sum+=a[i];
		    }
		  long target=x-sum;
		  int c=0;
		  for(int i=0;i<n;i++)
		  {
		      if(a[i]==target)
		      {
		          c++;
		      }
		  }
		    
		    if(c==1)
		    {
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DBLSCAN)