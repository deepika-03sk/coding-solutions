class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v=adj.size();
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<v;i++)
        {
            ans.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++)
        {
            boolean[] vis=new boolean[v];
            dfs(i,adj,vis);
            for(int j=0;j<v;j++)
            {
                if(vis[j] && j!=i)
                {
                    ans.get(j).add(i);
                }
            }
        }
        return ans;
    }
    void dfs(int node,ArrayList<ArrayList<Integer>>adj,boolean[] vis)
    {
        vis[node]=true;
        for(int next:adj.get(node))
        {
        if(!vis[next])
        {
            dfs(next,adj,vis);
        }
        }
    }
}