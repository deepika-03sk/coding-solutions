class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n=adj.size();
        int mod=1000000007;
        int[] indegree=new int[n];
        long[] dp=new long[n];
        for(int i=0;i<n;i++){
            for(int j:adj.get(i))
            {
                indegree[j]++;
            }
        }
        
        Queue<Integer> q=new ArrayDeque<>();
        ArrayList<Integer>topo=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            if(indegree[i]==0)
            {
                q.add(i);
            }
        }
      
        while(!q.isEmpty())
        {
            int node =q.poll();
            topo.add(node);
            for(int next:adj.get(node))
            {
                indegree[next]--;
                if(indegree[next]==0)
                {
                    q.add(next);
                }
            }
        }
        dp[v]=1;
        for(int i=topo.size()-1;i>=0;i--)
        {
            int node=topo.get(i);
             for(int next:adj.get(node))
            {
                dp[node]=(dp[node]+dp[next])%mod;
            }
            
        }
        return(int)dp[u];
    }
}