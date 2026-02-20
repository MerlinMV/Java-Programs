package abstraction_prgm;

abstract class Car
{
	abstract public void model();   //abstract method needs semicolon
	
	public void display()
	{
		System.out.println("Display method");
	}
}


class Maruthi extends Car
{

	@Override
	public void model() 
	{
		System.out.println("Maruthi Car");
	}
	
}

class Kia extends Car
{

	@Override
	public void model() 
	{
		System.out.println("Kia Car");
		
	}
	
}
public class Abstract_practice_prgm 
{

	public static void main(String[] args)
	{
		Maruthi obj=new Maruthi();
		obj.display();
		obj.model();

	}

}
