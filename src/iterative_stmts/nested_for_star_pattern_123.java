package iterative_stmts;

public class nested_for_star_pattern_123 
{

	public static void main(String[] args)
	{
		for(int i=1;i<=3;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=i;j++)       //inner loop = denotes columns
			{
				System.out.print(j);  //use 'print' to print the same line
			}
			System.out.println();

		}
		System.out.println();
		
		for(int i=1;i<=3;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=i;j++)       //inner loop = denotes columns
			{
				System.out.print(i);  //use 'print' to print the same line
			}
			System.out.println();

		}
	}
                                         
}
