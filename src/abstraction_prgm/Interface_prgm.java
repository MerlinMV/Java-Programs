package abstraction_prgm;


interface Bike
{
	abstract public void speedlimit();   //by default access modifier is public 
                                //by default all the method in the interface is abstract so we did'nt have to use abstract public void 
	public void accelarate();
	
	public void bikemethod();
}

class Honda implements Bike
{
	@Override
	public void speedlimit()
	{
		System.out.println("Honda Speed Limit");
	}
	
	@Override
	public void accelarate()
	{
		System.out.println("Honda accelerate");
	}

	@Override
	public void bikemethod() 
	{
		System.out.println("Bike method");
		
	}
	
}


class Himalaya implements Bike
{
	@Override
	public void speedlimit()
	{
		System.out.println("Himalaya Speed Limit");
	}
	
	@Override
	public void accelarate()
	{
		System.out.println("Himalaya accelerate");
	}

	@Override
	public void bikemethod() 
	{
		System.out.println("Bike method");
	}
	
}
public class Interface_prgm 
{

	public static void main(String[] args) 
	{

		Honda obj=new Honda();  //interface interface_refference_name=new class name();
		obj.speedlimit();
		obj.accelarate();
		obj.bikemethod();
		
		Himalaya obj1=new Himalaya();
		obj1.speedlimit();
		obj1.accelarate();
		obj1.bikemethod();
		
		//creating object using interface
//		Bike obj=new Honda();  //interface interface_refference_name=new class name();
//		obj.speedlimit();
//		obj.accelarate();
//		obj.bikemethod();
		
//		obj=new Himalaya();
//		obj.speedlimit();
//		obj.accelarate();
//		obj.bikemethod();
		
		
	}

}
