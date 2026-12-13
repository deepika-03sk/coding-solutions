# Reachable Rooms

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **n**  rooms and unidirectional gates represented by a 2D array  **gates[][]**, where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.

A room is considered  **reachable**  from another room if there exists a direct gate or a path consisting of one or more gates connecting them.

Return the total number of rooms that can be reached from every other room.

 **Examples:** 

```
Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output: 2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 
Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. 
```

```
Input: n = 2, gates[][] = [[1, 2]]
Output: 1
Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T18:59:48.857Z  

```java
class Solution {
    int reachableRooms(int n, int gates[][]) {
        // code here
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
                ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
                for(int i=0;i<n;i++)
                {
                   
                     adj.add(new ArrayList<>());
                      rev.add(new ArrayList<>());
                }
                for(int[] e:gates)
                {
                    int u=e[0]-1;
                    int v=e[1]-1;
                   adj.get(u).add(v);
                   rev.get(v).add(u);
                   
                }
                boolean vis[]= new boolean[n];
                int order[] =new int[n];
                 int next[] =new int[n];
                  int stack[] =new int[n];
                  int idx=0;
                  for(int i=0;i<n;i++)
                  {
                      if(vis[i])
                      continue;
                      int top=0;
                      stack[top]=i;
                      vis[i]=true;
                      while(top>=0)
                      {
                          int u=stack[top];
                          if(next[u]<adj.get(u).size())
                          {
                              int v=adj.get(u).get(next[u]++);
                              if(!vis[v])
                              {
                                  vis[v]=true;
                                  stack[++top]=v;
                                  
                              }
                             
                             } else
                              {
                                  order[idx++]=u;
                                  top--;
                              }
                          }
                      }
                      Arrays.fill(vis,false);
                       int comp[] =new int[n];
                        int size[] =new int[n];
                         int c=0;
                         for(int i=n-1;i>=0;i--)
                         {
                             int u=order[i];
                             if(vis[u])
                             continue;
                             int top=0;
                             stack[top]=u;
                             vis[u]=true;
                             comp[u]=c;
                             while(top>=0)
                             {
                                 int curr=stack[top--];
                                 size[c]++;
                                 for(int v: rev.get(curr))
                                 {
                                     if(!vis[v])
                                     {
                                         vis[v]=true;
                                         comp[v]=c;
                                         stack[++top]=v;
                                     }
                                 }
                             }
                             c++;
                         }
                         boolean out[]=new boolean[c];
                         for(int[] e:gates)
                         {
                             int u=e[0]-1;
                             int v=e[1]-1;
                             if(comp[u]!=comp[v])
                             {
                                 out[comp[u]]=true;
                             }
                         }
                         int ans=0;
                         int sinkc=0;
                         for(int i=0;i<c;i++)
                         {
                             if(!out[i])
                             {
                                 ans=size[i];
                                 sinkc++;
                             }
                         }
                         return sinkc==1 ? ans:0;
                  }

    }

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kill-captain-america0228/1)