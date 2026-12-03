# Directed Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a directed graph with  **V**  vertices, numbered from 0 to V - 1, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices reachable from vertex u through a directed edge, check whether the graph contains a cycle.

Return true if cycle exists, otherwise; return false.

 **Note:** The graph may have multiple connected components. Self-loops are allowed, but repeated edges are not allowed.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], []]

Output: true
Explanation: The diagram clearly shows a cycle 0 -> 1 -> 2 -> 0.
```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: false
Explanation: The graph does not contain any cycle.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T18:56:51.598Z  

```java
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v=adj.size();
        // code here
        boolean visited[] =new boolean[v];
        boolean path[]= new boolean[v];
        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                if(dfs(i,adj,visited,path))
                {
                    return true;
                }
            }
        }
        return false;
        
        
    }
    public boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean visited[],boolean path[])
    {
        visited[node]=true;
        path[node]=true;
        for(int x:adj.get(node))
        {
            if(!visited[x])
            {
                if(dfs(x,adj,visited,path))
                {
                    return true;
                }
            }
            else if(path[x])
            {
                return true;
            }
        }
        path[node]=false;
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)