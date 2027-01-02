class Solution {
    public int scoresSum(int[] nums) {
        int tot=0;
        for(int num:nums)
            {
                int[] freq=new int[10];
                while(num>0)
                {
                    int dig=num%10;
                    freq[dig]++;
                    num/=10;
                }
                for(int i=0;i<10;i++)
                {
                    if(freq[i]>=2)
                    {
                        tot+=i*freq[i];
                    }
                }
            }
        return tot;
    }
}