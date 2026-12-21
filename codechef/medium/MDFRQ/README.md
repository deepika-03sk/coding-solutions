# MDFRQ

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Mode of Frequencies

You are given an array $A$ of $N$ integers.

The **frequency** of a number is the number of times it appears in $A$.

Let $F$ be the list of the frequencies of all the different numbers in $A$, with one entry for each different number. Numbers that do not appear in $A$ are not included, so $F$ has exactly as many entries as there are different numbers in $A$.

The **mode** of $F$ is the value that appears most often in $F$. If several values appear in $F$ the same number of times, and that is the most, the mode is the **smallest** of them.

Print the mode of $F$.

 **Example:** for $A = [1, 1, 2, 2, 3]$, the number $1$ appears $2$ times, the number $2$ appears $2$ times and the number $3$ appears $1$ time. So $F = [2, 2, 1]$. The value $2$ appears twice in $F$ and the value $1$ appears once, so the mode of $F$ is $2$.

### Input Format
- The first line contains an integer $T$: the number of test cases.
- Each test case has two lines:
- The first line contains an integer $N$: the size of the array.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format

For each test case, print on a **separate line** the mode of $F$.

### Constraints
- $1 \le T \le 100$
- $1 \le N \le 10000$
- $1 \le A_i \le 10$
### Subtasks
- **Subtask 1 (30 points):** $1 \le N \le 100$.
- **Subtask 2 (70 points):** No additional constraints.
### Sample 1:
Input
Output
```
4
8
5 9 2 9 7 2 5 3
9
5 9 2 9 7 2 5 3 1
5
7 7 7 7 7
10
1 1 2 2 3 3 3 4 4 4
```
```
2
1
5
2
```
### Explanation:
- **Test case 1:** The numbers $2$, $5$ and $9$ appear $2$ times each, and the numbers $3$ and $7$ appear $1$ time each. So $F = [2, 1, 2, 1, 2]$ when listed in the order $2, 3, 5, 7, 9$. The value $2$ appears $3$ times in $F$ and the value $1$ appears $2$ times, so the mode is **$2$**.
- **Test case 2:** The numbers $2$, $5$ and $9$ appear $2$ times each, and the numbers $1$, $3$ and $7$ appear $1$ time each. So $F = [1, 2, 1, 2, 1, 2]$ when listed in the order $1, 2, 3, 5, 7, 9$. The values $1$ and $2$ each appear $3$ times in $F$, so it is a tie. The smaller one, **$1$**, is the mode.
- **Test case 3:** The only number is $7$, and it appears $5$ times. So $F = [5]$, and the mode is **$5$**.
- **Test case 4:** The numbers $1$ and $2$ appear $2$ times each, and the numbers $3$ and $4$ appear $3$ times each. So $F = [2, 2, 3, 3]$. The values $2$ and $3$ each appear $2$ times in $F$, so it is a tie. The smaller one, **$2$**, is the mode.

## Solution

**Language:** Java  
**Runtime:** 0.91 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:24:12.249Z  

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
		    int[] a= new int[n];
		    int[] c=new int[11];
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		        c[a[i]]++;
		        
		    }
		    int[] freq=new int[n+1];
		    for(int i=1;i<=10;i++)
		    {
		        if(c[i]>0)
		        {
		            freq[c[i]]++;
		        }
		    }
		    int ans=0;
		    int max=0;
		    for(int i=1;i<=n;i++)
		    {
		        if(freq[i]>max)
		        {
		            max=freq[i];
		            ans=i;
		        }
		    }
		    System.out.println(ans);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MDFRQ)