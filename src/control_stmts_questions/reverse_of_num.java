package control_stmts_questions;

public class reverse_of_num
{

	public static void main(String[] args)
	{
		int n=123,r=0,rev=0;  //r=to store the modulus fn value   ,  rev=to store the reversed value
	
		while(n>0)
		{
			r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		System.out.println("Reverse is ="+rev);
	}

}

//a=167  r=0   rev =0

      //1st iteration
//r=167%10=7   rev=0*10+7=7  a=167/10=16
//a=16  r=7  rev=7


        //2nd iteration
//r=16%10=6   rev=7*10+6=76  a=16/10=1
//a=1  r=6  rev=76


        //3rd iteration
//r=1%10=1   rev=76*10+1=761  a=1/10=0
//a=10  r=1  rev=761


        //4th iteration
//fail
