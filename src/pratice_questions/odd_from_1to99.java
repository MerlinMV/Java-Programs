package pratice_questions;

import java.util.Scanner;

public class odd_from_1to99
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		
		for(n=1;n<=99;n++)
		{
			if(n%2!=0)
			{
				System.out.print(n+" ");
			}
		}

	}

}



//while

//int i=1
//while(i<100)
//{
//	System.out.println(i);
//	i+=2;
//}