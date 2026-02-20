package array_programs;

import java.util.Scanner;

public class for_each_2D 
{

	public static void main(String[] args) 
	{
		int[][]a=new int[3][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		
		for(int i=0;i<3;i++)     //row
		{
			for(int j=0;j<2;j++)   //column
			{
				a[i][j]=sc.nextInt();
			}
			
		}
	
//		for(int i=0;i<3;i++)     //row
//		{
//			for(int j=0;j<2;j++)   //column
//			{
//				System.out.print(a[i][j]+" ");
//			}
//		System.out.println();
			
//		}
		System.out.println("Entered numbers are:");
		for(int v[]:a)  //fetch values row wise are a[0][0] a[0][1] -two to single dimensional array
		{
			for(int v1:v)   //fetch values from single dimensional array, a[0][0] a[0][1]
			{
				System.out.print(v1+" ");  //display each cell value
			}
			System.out.println();
		}
	}

}
