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
		    int[] a= new int[n];
		    int[] c=new int[11];
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		        c[a[i]]++;
		        
		    }
		    int[] freq=new int[n+1];
		    for(int i=1;i<=10;i++)
		    {
		        if(c[i]>0)
		        {
		            freq[c[i]]++;
		        }
		    }
		    int ans=0;
		    int max=0;
		    for(int i=1;i<=n;i++)
		    {
		        if(freq[i]>max)
		        {
		            max=freq[i];
		            ans=i;
		        }
		    }
		    System.out.println(ans);
		}

	}
}
