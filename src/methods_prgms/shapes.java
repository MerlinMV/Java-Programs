package methods_prgms;

import java.util.Scanner;

public class shapes
{
	int b=5,h=4;
    public void triangle()
    {
      double area = 0.5 *b * h; 
      System.out.println("Area of triangle="+area);
    }

    
    public void circle(int r)
    {
       double area = 3.14 * r * r;
       System.out.println("Area of circle="+area);
    }

  
     public int rectangle()
    {
        int area = b * h;
        return area;
    }

   
    public int square(int a)
    {
        int area = a * a;
        return area;
    }

    public static void main(String[] args)
    {
    	shapes obj=new shapes();
    	obj.triangle();
    	obj.circle(5);
    	
    	int c=obj.rectangle();
    	System.out.println("Area of rectangle="+c);
    	
    	int d=obj.square(5);
    	System.out.println("Area of square="+d);
    }
}
