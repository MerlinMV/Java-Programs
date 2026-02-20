package iterative_stmts;

public class for_digit_count 
{

	public static void main(String[] args)
	{

		int count=0;
		
		for(int n=3456;n>0;n=n/10)         //3456>0   345>0   34>0  3>0  0>0
		{
		                                  //quotient  -  3456/10=345   345/10=34   34/10=3   3/10=0   increase count after getting quotient
			count++;                       //               1             2           3          4
		}
		System.out.println("Count="+count);

	}

}
