package string_programs;

public class String_methods
{

	public static void main(String[] args)
	{
		//1.CONCAT()
		
		String s1="Hello";
		String s2="World";
		
		System.out.println(s1.concat(s2));   //concatenation-combain 2 strings
		
		System.out.println(1+2+s1+5+4+s2);  //o/p= 3hellow54world
	
		//when no: come before a string ,java adds them until it hits a string.
		//After that, everything turns into string concatenation.
	
	
	//2.CONTAINS()   - checks if a word is present in a sentence.
		
		String s3="Good Morning";
		System.out.println(s3.contains("Good"));  //case sensitive o/p is true
	
	 //3.Equals()  -compare 2 strings
		String s4=new String("Good Morning");
		
		if(s3==s4)     //Here s3 is given in literal and s4 is given in keyword , so we can't match that
		{
			System.out.println("Matching");
		}
		else
		{
			System.out.println("Not Matching");
		}
	
		System.out.println(s3.equals(s4));  //use this for correct output
	
	  //4.equalsIgnoreCase()      -only check the contents in s3 and s4 ,not case sensitive
		System.out.println(s3.equalsIgnoreCase(s4));   //true -not case sensitive
	
		
	  //5.toUpperCase()          -to print the values in upper case
		System.out.println(s4.toUpperCase()); 
	
		
	 //6.toLowerCase()          -to print the values in lower case
		System.out.println(s4.toLowerCase()); 
		
		
	  //7.trim()          -to remove white space from starting and ending
		String s5=" hi ";
		System.out.println(s5.trim()); 
		
	  //8.startsWith()          
		System.out.println(s4.startsWith("Good")); 
		
		
	 //9.endsWith()          
		System.out.println(s4.endsWith("MorninG"));   //case sensitive
				
		
	 //10.length()          
		System.out.println(s4.length());    //also include the white space
				
	
	 //11.charAt(index position)          
		System.out.println(s4.charAt(3));    //starts from zero
				
		
	 //12.substring((begin index,end index))   //part of a string prints       
		System.out.println(s4.substring(2,6));    //end index not considered, index starts from zero
					
		
	 //13.split()         =split a sentence based on a expression  
		
		String s6="hi good morning, how are you?";
		
		String ar[]=s6.split(" ");    //split the string s6 into words there is a space and store them in an array ar
		//we need to store multiple values that is why we use array 
		
		for(String v: ar)
		{
			System.out.println(v);
		}
		 
	  //14.toCharArray()   =convert a string into an array of characters		
		
		String s8="java pgm";
		char ab[]=s8.toCharArray();
		
		for(char v:ab)
		{
			System.out.println(v);
		}
		
		
		//15.replace()  = replaces characters or words in a string
		//change the content of s6 that is good morning to good evening
	
		System.out.println(s6.replace("morning" ,"evening"));  
		
	
	}

}
