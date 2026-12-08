class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        long INF=Long.MAX_VALUE/2;
        long[][] dist=new long[n][n];
         long[][] wt=new long[n][n];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dist[i],INF);
             Arrays.fill(wt[i],INF);
            dist[i][i]=0;
            wt[i][i]=0;
            
        }
        for(int u=0;u<n;u++)
        {
            for(ArrayList<Integer> edge : adj.get(u))
            {
                int v=edge.get(0);
                int w=edge.get(1);
                 wt[u][v]=Math.min(wt[u][v],w);
                dist[u][v]=Math.min(dist[u][v],w);
            }
        }
        long ans =INF;
        for(int k=0;k<n;k++)
        {
            for(int i=0;i<k;i++)
            {
            for(int j=i+1;j<k;j++)
            {
                if(dist[i][j]!=INF&&wt[i][k]!=INF&&wt[k][j]!=INF)
                {
                    ans=Math.min(ans,dist[i][j]+wt[i][k]+wt[k][j]);
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                dist[i][j]=Math.min(dist[i][j],dist[i][k]+dist[k][j]);
            }
        }
    }
    return (int)ans;
}
}