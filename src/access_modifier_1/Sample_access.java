package access_modifier_1;

public class Sample_access
{

	public static void main(String[] args)
	{
		Acess_modifier_prgm obj=new Acess_modifier_prgm ();
		//System.err.println(obj.a);       //a is a private variable so we cannot access outside the class
		System.out.println("b is a default modifier:"+obj.b);
		System.out.println("c is a protected modifier:"+obj.c);
		System.out.println("d is a public modifier:"+obj.d);
		
	}

}
