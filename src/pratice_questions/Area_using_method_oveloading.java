package pratice_questions;


public class Area_using_method_oveloading
{

	
	public void sum(int a)
	{
		int area=a*a;
		System.out.println("Area of Square:"+area);
	}
	
	public void sum(int a, int b)
	{
		int area=a*b;
		System.out.println("Area of Rectangle:"+area);
	}
	public static void main(String[] args)
	{
		Area_using_method_oveloading obj=new Area_using_method_oveloading();
		obj.sum(5);
		obj.sum(2, 3);

	}

}
