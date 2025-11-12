package oopsConcept;

public abstract class DemoAbsClass
{

	 int x = 300;
	
	
	public void meth1()
	{
		x=400;
		System.out.println("this is concrete method");
	}
	
	public abstract void meth2();
	
	
	
	public static void main(String[] args) {
	
		//DemoAbsClass da= new DemoAbsClass();
		
	}
	
}
