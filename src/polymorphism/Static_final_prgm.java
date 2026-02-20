package polymorphism;

public class Static_final_prgm 
{
	int id=1;
	static String company_name="Luminar";    //1.static variable can be call without using object,2.unique values used in static variable,3.value of the static variables can be updated

	//final double pi=3.14;
	static final double pi=3.14;   //by using static final we cannot call object during printing otherwise we can call object like in the 18th line
	
	public static void main(String[] args) 
	{
		Static_final_prgm obj=new Static_final_prgm();       //id=1 is an instance variable we cannot call it without the calling object so we use static for calling without using object
		System.out.println(obj.id);         //instance variable
		System.out.println(company_name);     //static variable so object not needed to call(we can call the static name directly into the printing stmt)
		System.out.println(company_name="abc");   //static variable values can be updated 
		
	//	System.out.println(obj.pi);   //final value cannot be updated
	//	System.out.println(obj.pi=6.39);    //cannot update because final value is constant
		
		System.out.println(pi);   //here we cannot call object because we use static final  (static final=we can call the unique values to call without calling object)
	}

}

