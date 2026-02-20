package control_statments;

public class Else_if_ladder 
{
	public static void main(String[] args) 
	{
		int a=10,b=5,c=7;
		
		if(a>b && a>c)
		{
			System.out.println("A is larger");
		}
		else if(b>a && b>c)
		{
			System.out.println("B is larger");
		}
		else
		{
			System.out.println("C is larger");
		}
	}
}
