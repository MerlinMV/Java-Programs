package string_programs;

import java.util.Scanner;

public class string_palindrome 
{

	public static void main(String[] args) 
	{
		String rev="";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value:");
		String a=sc.nextLine();
		System.out.println(a);
		
		String temp=a;
		System.out.println("Length of the name is "+a.length());
		
		int b=a.length()-1;     //print the index 5
		System.out.println(a.charAt(b));
		for(int i=b;i>=0;i--)
		 {
		// System.out.print(a.charAt(i));
			 
			 rev+=a.charAt(i); 
		 }
		 System.out.println(rev);
		 
		 if(temp.equals(rev))
		 {
			 System.out.println("Enter the value:");
		 }
		 else
		 {
			 System.out.println("not palindrome");
		 }
	}

}
