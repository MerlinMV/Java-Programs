package oops_concept_pratice_question;

import java.util.Scanner;

public class Average_using_parameterised_constructor
{
	int a,b,c;
	
	public Average_using_parameterised_constructor(int a,int b, int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
	}
	
	public int Average()
	{
		return((a+b+c)/3);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the numbers:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();

		Average_using_parameterised_constructor obj=new Average_using_parameterised_constructor(a,b,c);
		System.out.println("Average ="+obj.Average());
	}

}
