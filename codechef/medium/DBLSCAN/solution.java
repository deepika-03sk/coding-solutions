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
		    int x=sc.nextInt();
		    int[] a=new int[n];
		    long sum=0;
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		        sum+=a[i];
		    }
		  long target=x-sum;
		  int c=0;
		  for(int i=0;i<n;i++)
		  {
		      if(a[i]==target)
		      {
		          c++;
		      }
		  }
		    
		    if(c==1)
		    {
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}

	}
}
