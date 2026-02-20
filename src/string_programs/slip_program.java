package string_programs;

public class slip_program 
{

	public static void main(String[] args)
	{
		String s="Testing Training Center";
		String a[]=s.split(" ");
		int len=a.length-1;
		
		for(int i=len;i>=0;i--)
		{
			System.out.println(a[i]+" ");
		}
	}

}
