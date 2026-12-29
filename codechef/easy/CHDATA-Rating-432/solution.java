import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int F=sc.nextInt();
		int C=sc.nextInt();
	    int G=sc.nextInt();
	    int planB = C * G;

        if (F < planB) {
            System.out.println("A");
        } else if (planB < F) {
            System.out.println("B");
        } else {
            System.out.println("EQUAL");
        }

	}
}
