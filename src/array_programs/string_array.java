package array_programs;

import java.util.Scanner;

public class string_array 
{

	public static void main(String[] args) 
	{
		String b[]=new String[2];
		
		String[] a=new String[3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		
		for(int i=0;i<3;i++)   //i=0 ->position  , i<3  -> size
		{
			a[i]=sc.next();
		}
		
		System.out.println("Entered numbers:");
		for(int i=0;i<3;i++)   //i=0 ->position  , i<3  -> size
		{
			System.out.println(a[i]);   //to fetch value from each location
		}
	}

}
