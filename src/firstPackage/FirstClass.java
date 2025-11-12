package firstPackage;

 public class FirstClass 
{

	int a = 10;  //global variable
	float b = 10.5f;
	char c = 'x';
	String d = "java"; //immutable
	
	
	
	boolean e = true;
	
	public String name  ="Selenium";
	
	 public void printValues()
	{
		 d = "Core Java";
		 
		 StringBuffer sb = new StringBuffer("Automation");
		 
		// sb.append(" Testing");
		 sb.insert(0, "Selenium ");
		 
		 System.out.println(sb.reverse());
		 
		 
		 System.out.println(sb);
		 
		final int a = 20;  //local variable
		// a=30;
		
		System.out.println(a);  //20
		
		System.out.println(b);
		
		System.out.println(c);
		
		System.out.println(d);
		
		System.out.println(e);
	}
	
	 public void meth2()
	{
		System.out.println(name);
		System.out.println(a);  //10
	}
	
	public static void main(String[] args) 
	{
		FirstClass abc = new FirstClass();  //create object of the class
		
		abc.printValues();
		
		abc.meth2();
		
		
		System.out.println(abc.name);
		
	
	}
	
}
