package array_programs;

import java.util.Scanner;

public class for_each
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
		
	//	System.out.println("Entered numbers:");
	//	for(int i=0;i<3;i++)   //i=0 ->position  , i<3  -> size
    //		{
	//		System.out.println(a[i]);   //to fetch value from each location
	//	}
		
		System.out.println("Numbers are:");
		for(int v:a)        //v-variable, to print the value in the array a to the variable v
		{
			System.out.println(v);
		}
	}

}
