package control_stmts_questions;

public class palindrome
{

	public static void main(String[] args) 
	{
		int n=121,r=0,rev=0,t=n; //r=to store the reversed value  , t=is a temporary variable
		
		while(n>0)
		{
			r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		System.out.println("Reverse is ="+rev);
		if(t==rev)
		{
			System.out.println("Is a palindrome");  //n=121 
		}
		else
		{
			System.out.println("Not a palindrome");  //n=123
		}
	}

}
