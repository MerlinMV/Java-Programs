package array_programs;

import java.util.Scanner;

public class sum_of_array 
{

	public static void main(String[] args)
	{
		int ar[]=new int[4];
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numbers:");
		
		for(int i=0;i<4;i++)
		{
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
		}
		System.out.println("Sum="+sum);
	}

}
