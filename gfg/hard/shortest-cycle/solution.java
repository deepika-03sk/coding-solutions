class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v=adj.size();
        int ans=Integer.MAX_VALUE;
        for(int st=0;st<v;st++)
        {
            int [] dist=new int[v];
            int [] parent=new int[v];
            Arrays.fill(dist,-1);
            Arrays.fill(parent,-1);
            Queue<Integer>q=new LinkedList<>();
            q.add(st);
            dist[st]=0;
            while(!q.isEmpty())
            {
                int u=q.poll();
               
                for(int V:adj.get(u))
                {
                    if(dist[V]==-1)
                    {
                        dist[V]=dist[u]+1;
                        parent[V]=u;
                        q.add(V);
                    }
                    else if(parent[u]!=V)
                    {
                        ans=Math.min(ans,dist[u]+dist[V]+1);
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE?-1:ans;
    }
}