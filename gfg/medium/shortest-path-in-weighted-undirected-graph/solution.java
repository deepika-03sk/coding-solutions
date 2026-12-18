class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,int src, int dest) {
        // code here
        int n=adj.size();
        long[] dist=new long[n+1];
        Arrays.fill(dist,Long.MAX_VALUE);
        PriorityQueue<long[]> pq =new PriorityQueue<>(
            (a,b)->Long.compare(a[1],b[1])
            );
            dist[dest]=0;
            pq.add(new long[] {dest,0});
            while(!pq.isEmpty())
            {
                long[] curr=pq.poll();
                int u=(int)curr[0];
                long d=curr[1];
                if(d!=dist[u])
                continue;
                for(ArrayList<Integer> edge:adj.get(u-1))
                {
                    int v=edge.get(0);
                    int w=edge.get(1);
                    if(d+w<dist[v])
                    {
                        dist[v]=d+w;
                        pq.add(new long[]{v,dist[v]});
                    }
                }
            }
            if(dist[src]==Long.MAX_VALUE)
            {
                return new ArrayList<>(Arrays.asList(-1));
            }
            ArrayList<Integer> ans=new ArrayList<>();
            int u=src;
            long cost=0;
            ans.add(src);
            while(u!=dest)
            {
                int next=-1;
                for(ArrayList<Integer> edge:adj.get(u-1))
                {
                    int v=edge.get(0);
                    int w=edge.get(1);
                    if(dist[v]!=Long.MAX_VALUE && cost + w + dist[v]==dist[src])
                    {
                        if(next==-1|| v<next)
                        {
                            next=v;
                        }
                    }
                }
                if(next==-1)
                {
                    return new ArrayList<>(Arrays.asList(-1));
                }
                for(ArrayList<Integer> edge :adj.get(u-1))
                {
                    if(edge.get(0)==next)
                    {
                        cost+=edge.get(1);
                        break;
                    }
                }
                u=next;
                ans.add(u);
            }
            return ans;
        
    }
}