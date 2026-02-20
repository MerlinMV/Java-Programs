package oops_concept_pratice_question;

class Vehicle
{
	public void drive()
	{
		System.out.println("Vehicle class");
	}
}

class Car extends Vehicle
{

	@Override
	public void drive() 
	{
		System.out.println("Repairing a class");
		//super.drive();
	}
	
}
public class Vehicle_class_override
{

	public static void main(String[] args)
	{
		Car obj=new Car();
		obj.drive();
	}

}
