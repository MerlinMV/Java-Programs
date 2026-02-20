package exception_prgms;

public class Null_pointer_prgm
{

	public static void main(String[] args) 
	{
		try
		{
			String a=null;
			System.out.println(a);
		
			int c=a.length();
			System.out.println(c);
		}
		catch(NullPointerException e)
		{
			System.out.println(e.getMessage());
		}
	//	System.out.println("Hello");
		
		finally   //run every time(if try or catch true or false))
		{
			System.out.println("Finally session");
		}

	}

}
