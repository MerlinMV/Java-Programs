package control_statments;

public class Nested_if 
{

	public static void main(String[] args) 
	{
		int a=19 , w=40;
		if(a>18)
		{
			if(w>50)
		
			{
				System.out.println("Eligible for blood donation");
			}
			else
			{
				System.out.println("Not Eligible -underweight ");
			}
		}
		else
		{
			System.out.println("Not Eligible -min age is 18");
		}
	}
	}
