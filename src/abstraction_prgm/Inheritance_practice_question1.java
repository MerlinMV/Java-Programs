package abstraction_prgm;


interface BasicAnimal
{
	public void eat();  //abstract method
	
	public void sleep();
	
}



class Monkey
{
	public void jump()
	{
		System.out.println("Jump");
	}
	public  void bike()
	{
		System.out.println("Bike");
	}
	
}




class Human extends Monkey implements BasicAnimal
{
	
	public void speak()
	{
		System.out.println("speak");
	}

	@Override
	public void eat()
	{
		System.out.println("eat");
		
	}

	@Override
	public void sleep()
	{
		System.out.println("sleep");
	}
	
}


public class Inheritance_practice_question1
{

	public static void main(String[] args) 
	{
		Human obj=new Human();
		obj.eat();
		obj.sleep();
		obj.speak();
		obj.jump();
		obj.bike();
	}

}
