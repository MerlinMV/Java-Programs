package pratice_questions;

public class Amstrong
{

	public static void main(String[] args) 
	{
		int n=153,r=0,s=0;  //153 is a armstrong number
		int t=n;
		
		while(n>0)   //121>0  12>0  1>0
		{
			r=n%10;    //reminder 121%10=1  12%10=2  1%10=1
			r=r*r*r;   //0+1*1*1=1=1  1+2*2*2=9  9+1=10
			s=s+r;     //1  //9  //1
			n=n/10;    //quotient 121/10=12  12/10=1  1/10=0
		}
		
		//System.outprintln(n)
		//System.out.println(s);
		
		if(t==s)
		{
			System.out.println("Amstrong");
		}
		else
		{
			System.out.println("Not Amstrong");

		}
	}

}
