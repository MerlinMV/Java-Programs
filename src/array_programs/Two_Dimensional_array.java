package array_programs;

import java.util.Scanner;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class Two_Dimensional_array
{

	public static void main(String[] args)
	{
		//3x2 matrix
		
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


		//a[0][0]   a[0][1]
		//a[2][0]   a[1][1]
		//a[3][0]   a[2][1]
		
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


			


