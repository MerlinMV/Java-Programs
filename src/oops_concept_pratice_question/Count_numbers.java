package oops_concept_pratice_question;

import java.util.Scanner;

public class Count_numbers 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the no: of elements: ");
		int n=sc.nextInt();
		
		int a[]=new int[n];

		System.out.println("The elements are: ");
		for (int i=0; i<n; i++) 
		{
            a[i]= sc.nextInt();
		}   
		
		 int positive=0, negative=0, zero=0;

		 
	      for (int i=0;i<n;i++)
	      {
	            if (a[i] > 0)
	            {
	                positive++;
	            }
	            
	            else if (a[i]< 0)
	            {
	                negative++;
	            } 
	            
	            else
	            {
	                zero++;
	            }
	        }
	        
	        
	        System.out.println("Count of Positive numbers: "+positive);
	        System.out.println("Count of Negative numbers: "+negative);
	        System.out.println("Count of Zeros: "+zero);
	}

}
