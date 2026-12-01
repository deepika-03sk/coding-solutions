class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v=adj.size();
        boolean[] visited =new boolean[v];
        int[] par=new int[v];
        Arrays.fill(par,-1);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                visited[i]=true;
                q.add(i);
                while(!q.isEmpty())
                {
                    int node=q.poll();
                    for(int neigh:adj.get(node))
                    {
                        if(!visited[neigh])
                        {
                            visited[neigh]=true;
                            par[neigh]=node;
                            q.add(neigh);
                        }
                        else if(par[node]!=neigh)
                        {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
        
    }
}