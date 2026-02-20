package iterative_stmts;

public class while_prgm_true 
{

	public static void main(String[] args)
	{
		int c=1;
		
		while (true)
		{
			System.out.println("Count:"+c);
			c++;
			
			//Stop the loop after 10 iteration
			if(c>10)
			{
				break;
			}
		}
		
		//System.out.println("loop finished");
	}

}
