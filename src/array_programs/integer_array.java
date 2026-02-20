package array_programs;

import java.util.Scanner;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class integer_array 
{

	public static void main(String[] args)
	{
		int b[]=new int[2];
		
		int[] a=new int[3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		
		for(int i=0;i<3;i++)   //i=0 ->position  , i<3  -> size
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Entered numbers:");
		for(int i=0;i<3;i++)   //i=0 ->position  , i<3  -> size
		{
			System.out.println(a[i]);   //to fetch value from each location
		}
	}

}
