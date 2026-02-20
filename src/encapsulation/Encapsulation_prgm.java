package encapsulation;


class Demo
{
	private int a;
	private int b;
	
	//right click-source->generate getter and setter,->tick the check box
	public int getA() //getter method of 'a'
	{
		return a;
	}
	
	public void setA(int a)   //setter method of 'a'
	{
		this.a = a;  //instance variable of a
	}
	
	
	public int getB() 
	{
		return b;
	}
	
	public void setB(int b) 
	{
		this.b = b;
	}
	
}


public class Encapsulation_prgm 
{

	public static void main(String[] args) 
	{
		Demo obj=new Demo();
		//System.out.println(obj.a);   //can't access 'a',because 'a' is a private variable so we cannot access it outside the class
		obj.setA(5);
		System.out.println("Value of a:"+obj.getA());
		
		obj.setB(10);
		System.out.println("Value of b:"+obj.getB());

	}

}
