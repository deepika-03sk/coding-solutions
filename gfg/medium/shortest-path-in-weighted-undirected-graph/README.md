# Shortest Path from Source to Destination

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected weighted graph with **V** vertices numbered from **1** to **V**, represented by an adjacency list **adj[][][]**, where adj[u] contains pairs [v, w] representing an undirected edge between vertices **u** and **v** with weight **w**.

You are also given two vertices **src** and **dest**. Find the shortest path from src to dest.

- If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
- If no path exists between src and dest, return {-1}.

 **Note:** The graph contains only positive-weighted edges, and the adjacency list follows 1-based indexing.

 **Examples:** 

```
Input: adj[][][] = [[[2, 2], [4, 1]], [[1, 2], [5, 5], [3, 4]], [[2, 4], [4, 3], [5, 1]], [[1, 1], [3, 3]], [[2, 5], [3, 1]]], src = 1, dest = 5
Output: [1, 4, 3, 5]
Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.

``` ```
Input: adj[][][] = [[[2, 1], [3, 1]], [[1, 1], [4, 1], [5, 2]], [[1, 1], [4, 1]], [[2, 1], [3, 1], [6, 1]], [[2, 2], [6, 1]], [[4, 1], [5, 1]]], src = 1, dest = 6
Output: [1, 2, 4, 6]
Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6. 
Since [1, 2, 4, 6] is lexicographically smaller, it is returned.

``` ```
Input: adj[][][] = [[[2, 4]], [[1, 4], [3, 2]], [[2, 2]], [[5, 1]], [[4, 1]]], src = 1, dest = 5
Output: [-1]
Explanation: Since there is no path between vertices 1 and 5, so return [-1].

```

## Solution

**Language:** Java  
**Runtime:** 0.74 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T16:48:42.592Z  

```java
class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,int src, int dest) {
        // code here
        int n=adj.size();
        long[] dist=new long[n+1];
        Arrays.fill(dist,Long.MAX_VALUE);
        PriorityQueue<long[]> pq =new PriorityQueue<>(
            (a,b)->Long.compare(a[1],b[1])
            );
            dist[dest]=0;
            pq.add(new long[] {dest,0});
            while(!pq.isEmpty())
            {
                long[] curr=pq.poll();
                int u=(int)curr[0];
                long d=curr[1];
                if(d!=dist[u])
                continue;
                for(ArrayList<Integer> edge:adj.get(u-1))
                {
                    int v=edge.get(0);
                    int w=edge.get(1);
                    if(d+w<dist[v])
                    {
                        dist[v]=d+w;
                        pq.add(new long[]{v,dist[v]});
                    }
                }
            }
            if(dist[src]==Long.MAX_VALUE)
            {
                return new ArrayList<>(Arrays.asList(-1));
            }
            ArrayList<Integer> ans=new ArrayList<>();
            int u=src;
            long cost=0;
            ans.add(src);
            while(u!=dest)
            {
                int next=-1;
                for(ArrayList<Integer> edge:adj.get(u-1))
                {
                    int v=edge.get(0);
                    int w=edge.get(1);
                    if(dist[v]!=Long.MAX_VALUE && cost + w + dist[v]==dist[src])
                    {
                        if(next==-1|| v<next)
                        {
                            next=v;
                        }
                    }
                }
                if(next==-1)
                {
                    return new ArrayList<>(Arrays.asList(-1));
                }
                for(ArrayList<Integer> edge :adj.get(u-1))
                {
                    if(edge.get(0)==next)
                    {
                        cost+=edge.get(1);
                        break;
                    }
                }
                u=next;
                ans.add(u);
            }
            return ans;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1)