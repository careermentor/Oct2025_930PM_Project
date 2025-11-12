package firstPackage;

import java.nio.file.spi.FileSystemProvider;

public class Calculations 
{

	public boolean isEven(int num)
	{
		
		
		if(num%2 ==0)
		{
			//System.out.println("this number is even");
			return true;
			
		}
		
		else
		{
			//System.out.println("this number is odd");
			return false;
		}
		
	}
	
	
	
	public Calculations()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("this is sum of 2 numbers via constructor: " + c);
	} 
	
	public Calculations(int a, int b)
	{
		
		int c = a+b;
		System.out.println("this is addition of 2 numbers via constructor: " + c);
		
		
	}
	
	public int sum()  //no arguments/no parameter
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("this is sum of 2 numbers: " + c);
		
		float d = 20.5f;
		
		String name = "java";
		
		return c;
		
	}
	
	public int add(int a, int b)  //method declaration  //method with arguments/with parameter
	{
		int c = a+b;
		System.out.println("this is addition of 2 numbers: " + c);
		return c;
		
		//30,40, 50
		
	}
	
	
	public static void main(int a)
	{
		int b = a*a;
		System.out.println(b);
		
	}
	
	public static void main(String[] args)
	{
	
		Calculations cal1 = new Calculations(30, 40);
		
		Calculations cal2 = new Calculations();
		
		boolean x = cal1.isEven(10);
		System.out.println(x);
		
		//int x = cal1.sum();
		
		//int y = cal2.add(30, 40);
		//cal.add(y, 50);
		
		cal1.main(20);
		
	}
	
}
