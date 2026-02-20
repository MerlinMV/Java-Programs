package pratice_questions;

import java.util.Scanner;

public class even_or_odd
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		//char s;
		//do {
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		
			if( n%2==0)
			{
				System.out.println("even");
			}
			else
			{
				System.out.println("odd");
			}
		
        	//System.out.print("Do you want to enter again? (y/n): ");
           // s = sc.next().charAt(0);
        }//while(s == 'y' || s == 'Y');
       
        //	System.out.println("Thank You.");
	}

