# Graph Diameter

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected connected graph with V vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly connected to vertex u.

Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.

 **Note:**  The graph does not contain any cycles.

 **Examples:** 

```
Input: adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 4 to vertices 5 (4 -> 0 -> 1 -> 2 -> 5).

```

```
Input: adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 2 to vertices 6 (2 -> 0 -> 3 -> 1 -> 6).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T08:22:03.845Z  

```java
class Solution {
    int bfs(ArrayList<ArrayList<Integer>>adj,int st,int n)
    {
        
        boolean vis[] =new boolean[n];
        int dist[]=new int[n];
        Queue<Integer> q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        int far=st;
        while(!q.isEmpty())
        {
            int u=q.poll();
            far=u;
            for(int v:adj.get(u))
            {
                if(!vis[v])
                {
                    vis[v]=true;
                    dist[v]=dist[u]+1;
                    q.add(v);
                }
            }
        }
        return dist[far];
    }
    int bfsnode(ArrayList<ArrayList<Integer>>adj,int st,int n)
        {
        
        boolean vis[] =new boolean[n];
        int dist[]=new int[n];
        Queue<Integer> q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        int far=st;
        while(!q.isEmpty())
        {
            int u=q.poll();
            far=u;
            for(int v:adj.get(u))
            {
                if(!vis[v])
                {
                    vis[v]=true;
                    dist[v]=dist[u]+1;
                    q.add(v);
                }
            }
        }
        return far;
    }
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n=adj.size();
        int far=bfsnode(adj,0,n);
        return bfs(adj,far,n);
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-a-graph/1)