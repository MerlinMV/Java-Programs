package exception_prgms;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class File_not_found
{

	public static void main(String[] args) throws FileNotFoundException 
	{
		FileInputStream obj=new FileInputStream("c;//abc");

	}

}
