package iterative_stmts;

public class nested_for_patter_1234
{

	public static void main(String[] args)
	{
		
		//output-1234 1234 1234 1234
		
		for(int i=1;i<=4;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=4;j++)       //inner loop = denotes columns
			{
				System.out.print(j);  //use 'print' to print the same line
			}
			
			System.out.println();
		}
		
		System.out.println();
		
		//output-1111 2222 3333 4444
		
		for(int i=1;i<=4;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=4;j++)       //inner loop = denotes columns
			{
				System.out.print(i);  //use 'print' to print the same line
			}
			
			System.out.println();
		}
		
		

	}

}
