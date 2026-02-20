package javaprogram;

public class ADDITION 
{
	int a=10;int b=5;int c=0;

	public void add()
	{
		c=a+b;
		System.out.println("Result=");
		System.out.println("c");  //don't use "" for print the value of c
		System.out.println(c);   //to print the value of c
		System.out.println("Result="+c);   //+c is used for concatenation
	}
	
	public static void main(String[] args)
	{
		ADDITION obj =new ADDITION();   //()-default constructor
		obj.add(); 

	}

}
