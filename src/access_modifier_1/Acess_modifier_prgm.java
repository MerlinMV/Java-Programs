package access_modifier_1;

public class Acess_modifier_prgm 
{
private int a=5;
int b=10;              //here default access modifier is automatically set
protected int c=15;
public int d=20;


	public static void main(String[] args)
	{
		Acess_modifier_prgm obj=new Acess_modifier_prgm ();
		System.out.println("Private variable: "+obj.a);
		System.out.println("Default variable: "+obj.b);
		System.out.println("Protected variable: "+obj.c);
		System.out.println("Public variable: "+obj.d);
	}

}
