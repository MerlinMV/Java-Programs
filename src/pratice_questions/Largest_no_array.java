package pratice_questions;

import java.util.Scanner;

public class Largest_no_array
{

	public static void main(String[] args)
	{
		 int ar[] = new int[3];

	        System.out.println("Enter the numbers:");
	        Scanner sc = new Scanner(System.in);

	        for (int i = 0; i < 3; i++) 
	        {
	            ar[i] = sc.nextInt();
	        }

	        int largest = ar[0];

	        for (int i = 1; i < 3; i++)
	        { // Start from index 1
	            if (ar[i] > largest) 
	            {
	                largest = ar[i];
	            }
	        }

	        System.out.println("Largest = " + largest);
	}

}
