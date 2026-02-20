package string_programs;

import java.util.Scanner;

public class string_reverse 
{
	static String rev="";
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value:");
		String a=sc.nextLine();
		System.out.println(a);
		System.out.println(a.length());
		
		int b=a.length()-1;     //print the index 5
		System.out.println(a.charAt(b));
		for(int i=b;i>=0;i--)
		 {
		// System.out.print(a.charAt(i));
			 
			 rev+=a.charAt(i); 
		 }
		 System.out.println(rev);
	}

}








//public static void main(String[] args) 
//{
    //	Scanner sc=new Scanner(System.in);
	//  string rev="";
	//	System.out.println("Enter a value:");
	//	String a=sc.nextLine();
	//	System.out.println(a);
	//	System.out.println(a.length());
	//	
	//	int b=a.length()-1;     //print the index 5
	//	 System.out.println(a.charAt(b));
//	 
//	 for(int i=b;i>=0;i--)
//	 {
////	 System.out.print(a.charAt(i));
//		 
//		 rev+=a.charAt(i); 
//	 }
//	 System.out.println(rev);
//}




//merlin=nilrem