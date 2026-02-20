package polymorphism;

public class method_overloading
{
	int a=5,b=7,c=0;
	
	public void sum()
	{
		c=a+b;
		System.out.println(c);
	}

	

	public void sum(int a,int b)
	{
		c=a+b;
		System.out.println(c);
	}
	
	
	public void sum(int a,double b)    //changing the types of parameters as compared with the above
	{
		double c=a+b;
		System.out.println(c);
	}
	
	
	public void sum(double a,int b)     //changing the order of parameters
	{
		double c=a+b;
		System.out.println(c);
	}
	
	public static void main(String[] args)
	{
		method_overloading obj=new method_overloading();
		obj.sum();
		obj.sum(6, 8);
		obj.sum(5, 5.5);
		obj.sum(4.5, 5);
	}

}
