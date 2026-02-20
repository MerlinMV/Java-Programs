package iterative_stmts;

public class while_count_digits
{

	public static void main(String[] args) 
	{
		int n=3456 , count=0;
		
		while(n>0)          //3456>0   345>0   34>0  3>0  0>0
		{
			n=n/10;         //quotient  -  3456/10=345   345/10=34   34/10=3   3/10=0   increase count after getting quotient
			count++;        //               1             2           3          4
		}
		System.out.println("Count="+count);
	}

}
