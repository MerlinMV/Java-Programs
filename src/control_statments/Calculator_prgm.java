package control_statments;

public class Calculator_prgm 
{

	public static void main(String[] args) 
	{
		int a=10 , b=5;
		char c='*';
		switch(c)
		{
			case '+': System.out.println("Addition="+(a+b));
			break;
			
			case '-': System.out.println("Subtraction="+(a-b));
			break;
			
			case '*': System.out.println("Multiplication="+(a*b));
			break;
			
			case '/': System.out.println("Division="+(a/b));
			break;
			
			default:System.out.println("Invalid");
		}
	}

}
