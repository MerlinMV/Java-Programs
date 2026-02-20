package methods_prgms;

public class method_prgm
{
	
	//method without parameter and without return type
	int a=5,b=10,c=0;      //instance variable
	public void add()      
	{
		c=a+b;
		System.out.println("Addition:"+c);
	}
	
	
	//method with parameter and without return type
	public void sub(int a,int b)  //5th line instance variable and this parameter variable are different
	{
		c=a-b;
		System.out.println("Subtraction:"+c);
	}
	
	
	//method without parameter and with return type
	public int mul()
	{
		c=a*b;
		return c;     //must specify the return keyword whenever we declare method with return type
	}
	
	
	
	//method with parameter and with return type
	public double div(int a, int b)
	{
		c=a/b;
		return c;
	}
	
	
	
	public static int adds(int a,int b)
	{
		int c=a+b;
		return c;
	}
	
	public static void add1(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	
	public static void main(String[] args) 
	{
		method_prgm obj=new method_prgm();
		obj.add();
		obj.sub(6,4);
		System.out.println("Multiplication:"+obj.mul());
		System.out.println("Division:"+obj.div(5,2));
		
     	double d=obj.div(50, 2);    //method 2
	    System.out.println(d);
	    
	    System.out.println("Static method result:"+adds(10,5));   //adds()  method can be created using static variable,so it can be called without calling object
	    
	    
	    add1(10,2);          //static method-so we can call it without using object
	    
	    
	    int res=method_prgm.adds(50, 10);     //class.name.satic.variable name()
	    System.out.println("Static method result using class name:"+res);
	}
	

}
