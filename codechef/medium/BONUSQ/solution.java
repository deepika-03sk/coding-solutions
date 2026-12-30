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
		    int m=sc.nextInt();
		    int k=sc.nextInt();
		    String[] s=new String[n];
		    int[] c=new int[m];
		    int pass=0;
		    for(int i=0;i<n;i++)
		    {
		        s[i]=sc.next();
		        int scr=0;
		        for(int j=0;j<m;j++)
		        {
		            if(s[i].charAt(j)=='1')
		            {
		                scr++;
		            }
		        }
		        if(scr>=k)
		        {
		            pass++;
		        }
		        else if(scr==k-1){
		            for(int j=0;j<m;j++)
		            {
		                if(s[i].charAt(j)=='0')
		                {
		                    c[j]++;
		                }
		            }
		            
		        }
		    }
		    int max=0;
		    for(int j=0;j<m;j++)
		    {
		        max=Math.max(max,c[j]);
		    }
		    System.out.println(pass+max);
		}

	}
}
