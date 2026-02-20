package abstraction_prgm;


interface Bikes
{
	abstract public void speedlimit();  //need semicolon for abstract method
	public void accelerate();           //need semicolon for abstract method
}


interface Bike_details
{
	public void display();
	
}

class Suzuki implements Bikes , Bike_details   //MULTIPLE INHERITENCE(suzuki class inherit from bike and bike details)
{

	@Override
	public void display()
	{
		System.out.println("Suzuki");
	}

	@Override
	public void speedlimit()
	{
		System.out.println("Suzuki Speed Limit");
	}

	@Override
	public void accelerate() 
	{
		System.out.println("Suzuki accelerate");
	}
	
}


public class Interface_multiple
{

	public static void main(String[] args) 
	{
		Suzuki obj=new Suzuki();
		obj.speedlimit();
		obj.accelerate();
		obj.display();
		

	}

}
