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