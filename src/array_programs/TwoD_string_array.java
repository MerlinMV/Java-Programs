package array_programs;

import java.util.Scanner;

public class TwoD_string_array 
{

	public static void main(String[] args)
	{
		String[][]a=new String[3][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		
		for(int i=0;i<3;i++)     //row
		{
			for(int j=0;j<2;j++)   //column
			{
				a[i][j]=sc.next();
			}
			
		}
	
		for(int i=0;i<3;i++)     //row
		{
			for(int j=0;j<2;j++)   //column
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			
		}

	}

}
