import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a=new int[n];
		HashMap<Integer,Integer> first=new HashMap<>();
		HashMap<Integer,Integer>last=new HashMap<>();
		for(int i=0;i<n;i++)
		{
		    a[i]=sc.nextInt();
		    if(!first.containsKey(a[i]))
		    {
		        first.put(a[i],i);
		    }
		    last.put(a[i],i);
		}
		long sum=0;
		for(int x:first.keySet())
		{
		    sum+=last.get(x)-first.get(x);
		}
		System.out.println(sum);

	}
}
