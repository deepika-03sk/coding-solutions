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
		    String s=sc.next();
		    int ind=n-1;
		    for(int i=0;i<n-1;i++)
		    {
		        if(s.charAt(i)>s.charAt(i+1))
		        {
		            ind=i;
		            break;
		        }
		    }
		    String ans=s.substring(0,ind)+s.substring(ind+1);
		    System.out.println(ans);
		}

	}
}
