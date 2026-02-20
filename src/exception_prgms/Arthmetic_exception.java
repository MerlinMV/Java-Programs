package exception_prgms;

public class Arthmetic_exception 
{

	public static void main(String[] args) 
	{
		
		try
		{
			int a=10,b=0;
			int c=a/b;         //runtime exception- Arithmetic exception
			System.out.println(c);
		}
		
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Hello");
	}

}
