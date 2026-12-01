class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        int c[] =new int[n];
        Arrays.fill(c,-1);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++)
        {
            if(c[i]==-1)
            {
                q.add(i);
                c[i]=0;
                while(!q.isEmpty())
                {
                    int node=q.poll();
                    for(int x:adj.get(node))
                    {
                        if(c[x]==-1)
                    {
                        c[x]=1-c[node];
                        q.add(x);
                    }
                    else if(c[x]==c[node])
                    {
                        return false;
                    }
                    }
                }
            }
        }
        return true;
        
    }
}