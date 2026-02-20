package inheritance_prgm;


class Animal
{
	public void display1()
	{
		System.out.println("Animal class");
	}
	
}

class Dog extends Animal
{
	public void display2()
	{
		System.out.println("Dog class");
	}
	
}




class Puppy extends Dog     //animal-dog-puppy
{
	public void display3()
	{
		System.out.println("Puppy class");
	}
	
}



public class Multi_level
{

	public static void main(String[] args)
	{
		Puppy obj=new Puppy();
		obj.display1();
		obj.display2();
		obj.display3();
	}

}
