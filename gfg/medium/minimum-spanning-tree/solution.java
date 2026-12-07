class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        boolean[] vis=new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.add(new int[]{0,0});
        int sum=0;
        while(!pq.isEmpty())
        {
            int[] curr=pq.poll();
            int wei=curr[0];
            int node=curr[1];
            if(vis[node])
            {
                continue;
            }
            vis[node]=true;
            sum+=wei;
            for(ArrayList<Integer> edge:adj.get(node))
            {
                int adjnode=edge.get(0);
                int wt=edge.get(1);
                if(!vis[adjnode])
                {
                    pq.add(new int[] {wt,adjnode});
                }
            }
        }
        return sum;
    }
}