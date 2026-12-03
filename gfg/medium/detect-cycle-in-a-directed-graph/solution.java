class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v=adj.size();
        // code here
        boolean visited[] =new boolean[v];
        boolean path[]= new boolean[v];
        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                if(dfs(i,adj,visited,path))
                {
                    return true;
                }
            }
        }
        return false;
        
        
    }
    public boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean visited[],boolean path[])
    {
        visited[node]=true;
        path[node]=true;
        for(int x:adj.get(node))
        {
            if(!visited[x])
            {
                if(dfs(x,adj,visited,path))
                {
                    return true;
                }
            }
            else if(path[x])
            {
                return true;
            }
        }
        path[node]=false;
        return false;
    }
}