package abstraction_prgm;

abstract class Parent
{                           //abstract method needs semicolon
	abstract public void display();   //it is an abstract method,so it have only method declaration
	
	public void method1()       //normal method,so we give it implementation
	{
		System.out.println("Normal method");
	}
}

class Child extends Parent
{
	@Override
	public void display()
	{
		System.out.println("Abstract class method");
	}
}
public class Abstract_class 
{

	public static void main(String[] args)
	{
		Child obj=new Child();
		obj.display();
		obj.method1();

	}

}
