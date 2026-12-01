# Undirected Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with   V   vertices numbered from   0   to   V - 1 , represented by an adjacency list   adj[][] , where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

  Note:   The graph may consist of multiple connected components.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
Output: true
Explanation: 

1 -> 2 -> 0 -> 1 is a cycle.

```

```
Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
Output: false
Explanation: 

No cycle in the graph.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T14:55:45.230Z  

```java
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v=adj.size();
        boolean[] visited =new boolean[v];
        int[] par=new int[v];
        Arrays.fill(par,-1);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                visited[i]=true;
                q.add(i);
                while(!q.isEmpty())
                {
                    int node=q.poll();
                    for(int neigh:adj.get(node))
                    {
                        if(!visited[neigh])
                        {
                            visited[neigh]=true;
                            par[neigh]=node;
                            q.add(neigh);
                        }
                        else if(par[node]!=neigh)
                        {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)