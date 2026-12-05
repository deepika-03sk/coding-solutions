class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v=adj.size();
        boolean[] vis=new boolean[v];
        Stack<Integer> st=new Stack<> ();
        for(int i=0;i<v;i++)
        {
            if(!vis[i])
            {
                dfs(i,adj,vis,st);
            }
        }
        ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
        for(int i=0;i<v;i++)
        {
            rev.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++)
        {
            for(int x:adj.get(i))
            {
                rev.get(x).add(i);
            }
        }
        vis=new boolean[v];
        int c=0;
        while(!st.isEmpty())
        {
            int node=st.pop();
            if(!vis[node])
            {
                dfs2(node,rev,vis);
                c++;
            }
        }
        return c;
        
    }
    public void dfs(int node,ArrayList<ArrayList<Integer>>adj,boolean[] vis,Stack<Integer>st){
        vis[node]=true;
        for(int x:adj.get(node))
        {
            if(!vis[x])
            {
                dfs(x,adj,vis,st);
            }
        }
        st.push(node);
    }
    public void dfs2(int node,ArrayList<ArrayList<Integer>>rev,boolean[] vis)
    {
        vis[node]=true;
        for(int x:rev.get(node))
        {
            if(!vis[x])
            {
                dfs2(x,rev,vis);
            }
        }
    }
    
}