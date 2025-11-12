package oopsConcept;

import firstPackage.DemoInterface_QA1;

public class QA2 extends QA1
{
	
	final int x = 100;
	
	public void printValuex()
	{
		//x= 300;
		
		final int x = 200;
		//x=400;
		
		System.out.println(x); //200
		System.out.println(this.x); //100
		
		System.out.println(super.x);//500
		
		super.sum(40, 50);
	}
	

	public  QA2()
	{
		System.out.println("this is QA1");
	}

	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("Sum of a&b: " + c);
		
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("substratcion of a&b: " + c);
	}
	
	
	public static void main(String[] args) {
		
		
		QA2 q2 = new QA2();
		//q2.subs(30, 40);
		
		q2.sum(40, 50);
		
		//System.out.println(q2.name);
		
		//DemoEncaps de = new DemoEncaps();
		//System.out.println(de.getAge());
		
		//q2.meth5();
		
		q2.printValuex();
		
	}

	
	public void meth5() {
		System.out.println("QA1I method");
		
	}
	
}
