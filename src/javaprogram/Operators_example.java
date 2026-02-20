package javaprogram;

public class Operators_example 
{

	public static void main(String[] args)
	{
		
		//QUESTION 1
		int a=20 ,b=10;  // without using the 3rd value the output -> a=10 and b=20
		a=a-b;  //x=20-10=10
		System.out.println("a="+a);
		
		//current value of x=30
		b=a+b;  //30-10=20
		System.out.println("b="+b);
		
		System.out.println(); 
		
		//QUESTION 2
		int x=23 , y=45;
		System.out.println(x==y); 
		
		System.out.println(); 
		
		//QUESTION 3
		int m=55 ,n=70;
		System.out.println((m<50 && m<n)); 
		
		System.out.println(); 
		
		//QUESTION 4
		int z=17;
		System.out.println((z%10));
		
	}
}


