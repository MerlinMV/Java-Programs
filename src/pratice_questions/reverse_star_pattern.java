package pratice_questions;

import java.util.Scanner;

public class reverse_star_pattern
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n=sc.nextInt();
		
		for(int i=n;i>=1;i--)            //outer loop = denotes rows
		{
			for(int j=1;j<=i;j++)       //inner loop = denotes columns
			{
				System.out.print("*");  //use 'print' to print the same line
			}
			System.out.println(); 
		}
	}

}
