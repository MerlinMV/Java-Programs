package constuctor_prgm;

public class default_const
{
	int a;
	String name;
	
	public void display()
	{
		System.out.println("Value of a="+a);
		System.out.println("Value of name="+name);
		//a=0(value is initialized to instance variable with the help of default constructor)
	}

	public static void main(String[] args)
	{
		default_const obj=new default_const();       //default_const()->its a default constructor
		obj.display();
	}

}
