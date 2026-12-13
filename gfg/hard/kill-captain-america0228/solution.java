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
