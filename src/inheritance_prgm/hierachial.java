package inheritance_prgm;


class Vehicle
{
	public void display1()
	{
		System.out.println("Vehicle class");
	}
	
}

class Car extends Vehicle
{
	public void display2()
	{
		System.out.println("Car class");
	}
	
}


class Tata extends Vehicle    
{
	public void display3()
	{
		System.out.println("TATA class");
	}
	
}
public class hierachial
{

	public static void main(String[] args)
	{
		Car obj1=new Car();
		obj1.display1();
		obj1.display2();
	
		System.out.println();
		
		Tata obj2=new Tata();
		obj2.display1();
		obj2.display3();
	}

}
