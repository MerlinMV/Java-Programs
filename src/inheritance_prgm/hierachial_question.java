package inheritance_prgm;


class Member
{
	String name,address;
	int age,salary,phone_no;

	public void printDtails()
	{
		System.out.println("Name:"+name);
		System.out.println("Address:"+address);
		System.out.println("Age:"+age);
		System.out.println("Salary:"+salary);
		System.out.println("Phone Number:"+phone_no);
	}
	
}

class Employee extends Member
{
	String speci;
	
}

class Manager extends Member    
{
	String dept;
	 private void printdtails()
	 {
		

	}
}
	
public class hierachial_question 
{

	public static void main(String[] args)
	{
		Employee obj3=new Employee();
		obj3.name="Ann";
		obj3.address="abcd";
		obj3.age=25;
		obj3.salary=15000;
		obj3.phone_no=123456789;
		obj3.printDtails();
		obj3.speci = "BCA";
		System.out.println("Specification: " + obj3.speci);

		
		System.out.println();
		
		Manager obj4=new Manager();
		obj4.name="Ann";
		obj4.address="abcd";
		obj4.age=25;
		obj4.salary=15000;
		obj4.phone_no=123456789;
		obj4.printDtails();
		obj4.dept = "CS";  
		System.out.println("Department: " + obj4.dept);

		

	}

}
