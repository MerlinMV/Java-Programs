package polymorphism;

class Parent
{
	public void display()
	{
		System.out.println("Parent class");
	}
	
}

class Child extends Parent
{
//right click->source->override/implement methods->tick the check box
	@Override                //must use this keyword to override
	public void display()
	{
		System.out.println("Child class");
		//super.display();    //immediate parent class access
	}

	
}

public class method_overridding 
{

	public static void main(String[] args)
	{
		Child obj=new Child();
		obj.display();
	}

}
