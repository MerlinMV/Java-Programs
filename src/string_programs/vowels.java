package string_programs;

import java.util.Scanner;

public class vowels 
{

	public static void main(String[] args)
	{
		int count=0;
		System.out.println("Enter a string value:");
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		System.out.println(s1);
		
		char ar[]=s1.toCharArray();
		for(char v:ar)
		{
		
			if(v=='a'|v=='e'|v=='i'|v=='o'|v=='u')
			{
				count++;
				System.out.println(v);
			}
	
		System.out.println("Count of vowels="+count);
	}
}
}

