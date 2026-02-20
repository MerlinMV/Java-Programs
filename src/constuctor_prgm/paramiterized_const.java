package constuctor_prgm;

public class paramiterized_const
{

	int a,b;

	public paramiterized_const(int a,int b)
	{
		this.a=a;   //using 'this.a' refer to instance variable 'a'.
		this.b=b;
	}
	
	public void display()
	{
		System.out.println("Value of a="+a);
		System.out.println("Value of b="+b);
	}
	public static void main(String[] args) 
	{
		paramiterized_const obj=new paramiterized_const(2,3);
		obj.display();
	}

}
