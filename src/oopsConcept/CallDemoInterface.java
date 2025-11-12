package oopsConcept;

public class CallDemoInterface// implements DemoInterface
{

	
	public void meth3() {
		System.out.println("this is methdo3");
		
	}


	public void meth4() {
		System.out.println("this is method4");
		
	}

	public static void main(String[] args) {
		
		CallDemoInterface abc = new CallDemoInterface();
		
		abc.meth3();
		abc.meth4();
	}
	
}
