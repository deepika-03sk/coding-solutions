class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int odd =0;
        int st=-1;
        int n=adj.size();
        for(int i=0;i<n;i++)
        {
            int deg=adj.get(i).size();
            if(deg%2 !=0)
            {
                odd++;
            }
            if(deg>0)
            {
                st=i;
            }
        }
        if(st==-1)
        {
            return 2;
        }
        boolean vis[]=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        while(!q.isEmpty())
        {
            int node=q.poll();
            for(int x: adj.get(node))
            {
                if(!vis[x])
                {
                    vis[x]=true;
                    q.add(x);
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            if(adj.get(i).size()>0 && !vis[i])
            {
                return 0;
            }
        }
        
        
        
        
        if(odd ==0)
        {
            return 2;
        }
        else if(odd ==2)
        {
            return 1;
        }
        else
        return 0;
    }
}