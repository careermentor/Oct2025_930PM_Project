package oopsConcept;

public class QA1 
{
	String name = "java";
	
	
	int x = 500;
	
	
	public void sum(int a, int b)
	{
		int c = a+b;
		System.out.println("Sum of a&b: " + c);
		
	}
	
	
	public QA1()
	{
		System.out.println("this is QA1");
	}
	
	public void sum(int a, float b)
	{
		float c = a+b;
		System.out.println("Sum of a&b: " + c);
		
	}
	
	public void sum(int a, int b, int c)
	{
		int d = a+b+c;
		System.out.println("Sum of a&b&c: " + d);
		
	}
	
	public void sqsum(int a)
	{
		int b = a*a;
		System.out.println(b);
	}
	
	public void sqsum(String a)
	{
		System.out.println(a);
	}
	
	
	public static void main(String[] args) {
		QA1 q1 = new QA1();
		q1.sum(30, 40);  //1st method
		q1.sum(20, 20.5f);
		
		q1.sqsum(10);
		q1.sqsum(null);
		
		
		
	}
	
}
