package variable_programs;

public class variables 
{
	int a = 5; // instance variable
	static int d=20;
	
	public void mthd1()
	{
		System.out.println("Method 1");
		int b = 10; // local variable
		System.out.println(b);
	}

	public void mthd2() 
	{
		System.out.println("Method 2");
		int c = 15; // local variable
		System.out.println(a); // a- is an instance variable we can use anywhere in the class
		// System.out.println(b); //b -is local variable of method 1 , so it is not
		// accessed here
		System.out.println(c);
	}

	public static void main(String[] args) 
	{
		variables obj = new variables(); // object creation
		System.out.println(obj.a); // instance variables can be accesses only through object
		obj.mthd1();
		obj.mthd2();
		System.out.println(d); //static variable ,we can access it by without using object
		System.out.println("Static Variable");
		System.out.println(variables.d);
	}

}
