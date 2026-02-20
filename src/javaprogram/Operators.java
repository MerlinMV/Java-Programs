package javaprogram;

public class Operators
{

	public static void main(String[] args) 
	{
		int a=20,b=10;
		System.out.println("Arithmetic Operators");
		
		System.out.println(a+b);  //30
		System.out.println("a+b="+(a+b));   //a+b=30
		
		System.out.println(a-b);  //10
		System.out.println("a-b="+(a-b));   
		
		System.out.println("a*b="+(a*b));   
		
		System.out.println("a/b="+(a/b)); //Quotient  
		
		System.out.println("a%b="+(a%b));  //Reminder
		
		System.out.println();
		
		System.out.println("Assignment Operators");
		int c;
		c=b;  //left assigning c contains value of b
		System.out.println("a="+(a+=b));  //a=a+b 20+10=30  a=30
		System.out.println("a="+(a-=b)); 
		
		System.out.println();
		
		System.out.println("Relational Operators");
		int d=30; int f=40;
		
		System.out.println(d<f);    //return true  <40
		System.out.println(d<=f);   //return true  <=40  also include 40
		
		System.out.println(d>f);   //return false
		System.out.println(d>=f);  //return false
	
		System.out.println(d!=f);   //return true
		System.out.println(d==f);   //return false
		
		System.out.println();
		
		
		System.out.println("Logical Operators");
		String un="abc";
		String pswd="123";
		
		System.out.println(un=="xyz" && pswd=="1234");  //false
		System.out.println(un=="abc" || pswd=="1234");  //true
		System.out.println(!(un=="abcd"));  // (un=!abcd)u  n not equal to abcd
		System.out.println(!(un=="abc"));  // un not equal to abc that is value of un is abc so it is true but by using not operator the true become false
		
		System.out.println();		
		
		
		System.out.println("Unary Operators");
		// ++ increment by 1   ,  --  decrement by 1
		
		//Post increment -Perform action 1st ,then increment
		int i=3;
		System.out.println(i);       //3
		System.out.println(i++);    //3
		System.out.println(i);      //4
		System.out.println(i--);    //4
		
		//Pre increment - Increment 1st , then perform action
		int j=10;
		System.out.println(++j);     //11
		System.out.println(--j);    //10
		
		System.out.println();
		
		System.out.println("Ternary Operators");
		// ? , : Used for Decision making
		// variable=condition ? exp1 : exp2;
		//exp1 -Print when condition is true   ,   exp2 -Print when condition is false
		//Variable data type depends upon the type of exp
		
		int x=30 , y=40;
		String s =x>y? "x is greater" : "y is greater";
		System.out.println(s);
	
		
		
		
		
		
		
	}

}
