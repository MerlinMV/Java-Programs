package access_modifier_2;

import access_modifier_1.Acess_modifier_prgm;

public class Sample
{

	public static void main(String[] args)
	{
		Acess_modifier_prgm obj=new Acess_modifier_prgm ();
		//System.err.println(obj.a);     //a is a private modifier so we cannot access outside the class
		//System.out.println(obj.b);    //b is a default access modifier so we cannot access outside the package
		//System.out.println(obj.c);    //b is a protected access modifier so we cannot access directly outside the package
		System.out.println("d is a public modifier:"+obj.d);
	}

}
