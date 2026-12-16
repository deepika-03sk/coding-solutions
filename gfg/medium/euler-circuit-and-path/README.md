# Euler Circuit and Path

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An Eulerian Path is a path in a graph that visits every edge exactly once. An Eulerian Circuit is an Eulerian Path that starts and ends at the same vertex.

Given an undirected graph represented by an adjacency list **adj[][]**, where adj[i] contains all vertices connected to vertex i by an edge, determine whether the graph contains an Eulerian Path or an Eulerian Circuit.

- Return 2 if the graph contains an Eulerian Circuit.
- Return 1 if the graph contains an Eulerian Path but not an Eulerian Circuit.
- Return 0 if the graph contains neither.

 **Examples** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1]]

Output: 2
Explanation: Following is an eulerian circuit in the mentioned graph: 1 -> 2 -> 0 -> 1
``` ```
Input: adj[][] = [[1, 2], [0], [0]]

Output: 1
Explanation: Following is an eulerian path in the mentioned graph: 1 -> 0 -> 2
```

## Solution

**Language:** Java  
**Runtime:** 0.64 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T17:00:46.902Z  

```java
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int odd =0;
        int st=-1;
        int n=adj.size();
        for(int i=0;i<n;i++)
        {
            int deg=adj.get(i).size();
            if(deg%2 !=0)
            {
                odd++;
            }
            if(deg>0)
            {
                st=i;
            }
        }
        if(st==-1)
        {
            return 2;
        }
        boolean vis[]=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        while(!q.isEmpty())
        {
            int node=q.poll();
            for(int x: adj.get(node))
            {
                if(!vis[x])
                {
                    vis[x]=true;
                    q.add(x);
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            if(adj.get(i).size()>0 && !vis[i])
            {
                return 0;
            }
        }
        
        
        
        
        if(odd ==0)
        {
            return 2;
        }
        else if(odd ==2)
        {
            return 1;
        }
        else
        return 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/euler-circuit-and-path/1)