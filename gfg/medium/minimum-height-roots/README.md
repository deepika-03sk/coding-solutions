# Minimum Height Roots

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with tree characteristics, consisting of  **V**  vertices numbered from  **0**  to **V-1**, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices connected to vertex u.

Any vertex can be chosen as the root of the tree. Find all the vertices that, when chosen as the root, result in the minimum possible height of the tree.

 **Note:**  The height of a rooted tree is defined as the maximum number of edges on the path from the root to any leaf node. Return the resulting vertices in any order.

 **Examples:** 

```
Input: adj[][] = [[2], [2], [0, 1, 3], [2, 4], [3]]
   
Output: [2, 3]
Explanation: If we choose vertices 2 or 3 as the root, the resulting tree has the minimum possible height, which is 2.
  

```

```
Input: adj[][] = [[1, 2, 3], [0], [0], [0]]
   
Output: [0]
Explanation: Only vertex 0 as root gives the minimum possible height, which is 1.
  
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T15:55:47.491Z  

```java
class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n=adj.size();
        ArrayList<Integer> ans=new ArrayList<>();
        if(n==1)
        {
            ans.add(0);
            return ans;
        }
        int[] deg =new int[n];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++)
        {
            deg[i]=adj.get(i).size();
            if(deg[i]==1)
            {
                q.add(i);
            }
        }
        int rem=n;
        while(rem>2)
        {
            int size =q.size();
            rem-=size;
            for(int i=0;i<size;i++)
            {
                int u=q.poll();
                for(int v:adj.get(u))
                {
                    deg[v]--;
                    if(deg[v]==1)
                    {
                        q.add(v);
                    }
                }
            }
        }
        while(!q.isEmpty())
        {
            ans.add(q.poll());
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-height-roots/1)