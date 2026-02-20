package iterative_stmts;

public class nested_for_prgm1
{

	public static void main(String[] args)
	{
		for(int i=1;i<=3;i++)            //outer loop = denotes rows
		{
			for(int j=1;j<=4;j++)       //inner loop = denotes columns
			{
				System.out.print("*");  //use 'print' to print the same line
			}
			
			System.out.println();
		}

	}

}
