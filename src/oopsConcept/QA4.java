package oopsConcept;

public class QA4 extends QA2 implements QA3I
{

	
	public void division(int a, int b)
	{
		int c = a/b;
		System.out.println("divison of a&b: " + c);
	}
	
	
	
	
	public static void main(String[] args) {
		
		
		QA4 q4 = new QA4();
		q4.division(40, 20);;
		
		//q4.multi(20, 30);
		
		q4.subs(30, 40);
		
		q4.sum(40, 50);
		
		//System.out.println(q4.name);
		
		q4.meth3();
		q4.meth4();
		
		DemoStaticKeyword.printValueX();
		
	}




	public void meth3() {
	
		System.out.println("this is methods of QA3I");
		
	}




	
	public void meth4() {
		System.out.println("this is methods of QA4I");
		
	}
	
}
