# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T19:03:25.814Z  

```java
class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        long INF=Long.MAX_VALUE/2;
        long[][] dist=new long[n][n];
         long[][] wt=new long[n][n];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dist[i],INF);
             Arrays.fill(wt[i],INF);
            dist[i][i]=0;
            wt[i][i]=0;
            
        }
        for(int u=0;u<n;u++)
        {
            for(ArrayList<Integer> edge : adj.get(u))
            {
                int v=edge.get(0);
                int w=edge.get(1);
                 wt[u][v]=Math.min(wt[u][v],w);
                dist[u][v]=Math.min(dist[u][v],w);
            }
        }
        long ans =INF;
        for(int k=0;k<n;k++)
        {
            for(int i=0;i<k;i++)
            {
            for(int j=i+1;j<k;j++)
            {
                if(dist[i][j]!=INF&&wt[i][k]!=INF&&wt[k][j]!=INF)
                {
                    ans=Math.min(ans,dist[i][j]+wt[i][k]+wt[k][j]);
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                dist[i][j]=Math.min(dist[i][j],dist[i][k]+dist[k][j]);
            }
        }
    }
    return (int)ans;
}
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)