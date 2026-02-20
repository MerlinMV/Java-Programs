package pratice_questions;

import java.util.Scanner;

public class do_while_for_user_enter_two_numbers
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int a,b;
		int s;

        do {
            System.out.print("Enter first number: ");
            a = sc.nextInt();

            System.out.print("Enter second number: ");
            b = sc.nextInt();
            
            System.out.println("Sum:"+(a+b));
            
            System.out.print("Do you want to enter again? (y/n): ");
            s = sc.next().charAt(0);

        } while (s == 'y' || s == 'Y');

        System.out.println("Thank You.");
      
	}
}
