import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int maxStreak(int[] a,int n)
    {
        int c=0;
        int max=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]>0)
            {
                c++;
                max=Math.max(max,c);
            }
            else{
                c=0;
            }
        }
        return max;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0)
		{
		    int n=sc.nextInt();
		    int[] a=new int[n];
		    int[] b=new int[n];
		    for(int i=0;i<n;i++)
		    {
		        a[i]=sc.nextInt();
		    }
		    for(int i=0;i<n;i++)
		    {
		        b[i]=sc.nextInt();
		    }
		    int tara=maxStreak(a,n);
		    int neel=maxStreak(b,n);
		    if(tara>neel)
		    {
		        System.out.println("TARA");
		    }
		    else if(neel>tara){
		        System.out.println("NEEL");
		        
		    }
		    else{
		        System.out.println("DRAW");
		    }
		}

	}
}
