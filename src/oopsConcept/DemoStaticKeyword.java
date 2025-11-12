package oopsConcept;

public class DemoStaticKeyword
{

	static int x = 100;
	
	public static void printValueX()
	{
		
		System.out.println(x);
	}
	
	public void meth2()
	{
		System.out.println("this is non static method");
	}
	
	
	public static void main(String[] args) {
		
		DemoStaticKeyword ds = new DemoStaticKeyword();
		ds.meth2();
		
		DemoStaticKeyword.printValueX();
	}
}
