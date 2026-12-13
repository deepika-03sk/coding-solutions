class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        int vis[] =new int[n];
        int dep[]=new int[n];
        int ans=-1;
        for(int i=0;i<n;i++)
        {
            if(vis[i]!=0)
            continue;
            int curr=i;
            int step=0;
            while(curr !=-1 && vis[curr]==0)
            {
                vis[curr]=1;
                dep[curr]=step++;
                if(adj.get(curr).size()==0)
                curr=-1;
                else 
                curr=adj.get(curr).get(0);
            }
            if(curr!=-1 && vis[curr]==1)
            {
                ans=Math.max(ans,step-dep[curr]);
            }
            curr=i;
            while(curr!=-1 && vis[curr]==1)
            {
                vis[curr]=2;
                if(adj.get(curr).size()==0)
                curr=-1;
                else
                curr=adj.get(curr).get(0);
            }
        }
        return ans;
    }
}