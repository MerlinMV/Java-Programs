package inheritance_prgm;

class Parent
{
	public void display()
	{
		System.out.println("Parent class");
	}
	
}

class Child extends Parent
{
	public void dis()
	{
		System.out.println("Child class");
	}
	
}



public class single_level 
{
	public static void main(String[] args) 
	{
		Child obj=new Child();
		obj.display();
		obj.dis();

	}

}
