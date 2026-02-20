package access_modifier_2;

import access_modifier_1.Acess_modifier_prgm;

public class Inherit extends Acess_modifier_prgm 
{

	public static void main(String[] args) 
	{
		Inherit obj=new Inherit();
		System.out.println("c is a protected modifier:"+obj.c);
		System.out.println("d is a public modifier:"+obj.d);
	}

}
