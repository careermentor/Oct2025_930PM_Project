package oopsConcept;

public class CallDemoAbsClass extends DemoAbsClass
{

	
	public void meth2() 
	{
		System.out.println("this is my password");
	}

	
	public static void main(String[] args) 
	{
		CallDemoAbsClass dc = new CallDemoAbsClass();
		dc.meth1();
		dc.meth2();
		
	}
}
