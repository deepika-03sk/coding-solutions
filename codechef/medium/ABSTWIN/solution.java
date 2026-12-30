import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0)
		{
		    int n=sc.nextInt();
		    int[] a=new int[n];
		    int[] c=new int[n+1];
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		        c[a[i]]++;
		    }
		    int max=0;
		    int snd=-1;
		    int count=0;
		    int first=-1;
		    
		    for(int i=1;i<=n;i++)
		    {
		        if(c[i]>max)
		        {
		          
		            max=c[i];
		            count =1;
		            first=i;
		            snd=-1;
		        }
		        else if(c[i]==max)
		        {
		            count++;
		            snd=i;
		        }
		    }
		    int ans=0;
		    if(count==1)
		    {
		        ans=1;
		    }
		    else if(count ==2){
                    for(int i=0;i<n;i++)
                    {
                        if(c[i+1]==max)
                        {
                            if(a[i]==(i+1 == first ? snd :first))
                            {
                                ans++;
                            }
                        }
                    }
		    }
		    System.out.println(ans);
		        
		}

	}
}
