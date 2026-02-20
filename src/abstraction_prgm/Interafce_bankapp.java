package abstraction_prgm;

import java.util.Scanner;

interface Bank
{
	public void Account_details();
	public void Balance();
	public void Withdraw();
	public void Deposit();
	
}

class SBI implements Bank
{
	Scanner sc=new Scanner(System.in);
	static String Bank_name="SBI";
	String accountholder;
	int accountno;
	int balance=1000;

	
	@Override
	public void Account_details() 
	{
		System.out.println("Bank Name");
		System.out.println("Enter the account holder name:");
		accountholder=sc.next();
		
		System.out.println("Enter the account number:");
		accountno=sc.nextInt();
		
		System.out.println();
		System.out.println("Account holder:"+accountholder);
		System.out.println("Account number:"+accountno);
		
	}

	@Override
	public void Balance()
	{
		System.out.println("Balance is:"+balance);
		System.out.println();
	}

	@Override
	public void Withdraw()
	{
		System.out.println("Enter the amount to withdraw:");
		int withdraw=sc.nextInt();
		
		if(balance >= withdraw)
		{
			balance=balance-withdraw;
			System.out.println("The reaming balance is:"+balance);
		}
		else
		{
			System.out.println("Insufficient balance");
		}
	 }
	@Override
	public void Deposit()
	{
		System.out.println("Enter the amount to deposit:");
		int deposite=sc.nextInt();
		balance=deposite+balance;
		System.out.println("Updated balance is:"+balance);
	}
	
	
}

public class Interafce_bankapp
{

	public static void main(String[] args) 
	{
		SBI obj=new SBI();
		System.out.println("Welcome to SBI");
		System.out.println("Choosse an option");
		System.out.println("1.Account details 2.Balance 3.Deposit 4.Withdraw!");
		
		Scanner sc=new Scanner(System.in);
		int opt=sc.nextInt();
		
		switch(opt)
		{
		case 1:obj.Account_details();
		break;
		
		case 2:obj.Balance();
		break;
		
		case 3:obj.Deposit();
		break;
		
		case 4:obj.Withdraw();
		break;
		}
		
		
		
	}

}
