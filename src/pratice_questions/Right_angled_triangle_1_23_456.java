package pratice_questions;

import java.util.Scanner;

public class Right_angled_triangle_1_23_456
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n=sc.nextInt();
		int num=1;
		
		for(int i=1;i<=4;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=i;j++)       //inner loop = denotes columns
			{
				System.out.print(num);
				num++;
			}
			System.out.println(); 
		}
	}

}
