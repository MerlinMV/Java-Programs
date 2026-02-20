package scanner_prgms;

import java.util.Scanner;

public class calculator
{

	public static void main(String[] args) 
	{
		int a=10 , b=5;
		char c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		System.out.println("Choose an operation:");
		c=sc.next().charAt(0);

		switch(c)
		{
			case '+': System.out.println("Addition="+(a+b));
			break;
			
			case '-': System.out.println("Subtraction="+(a-b));
			break;
			
			case '*': System.out.println("Multiplication="+(a*b));
			break;
			
			case '/': 
				if(b==0)
				{
					System.out.println("Invalid value");
				}
				else
				{
					System.out.println("Division="+a/b);
				}
			
			break;
			
			default:System.out.println("Invalid");
		}

	}

}
