package secondPkg;

import java.io.File;

import firstPackage.FirstClass;

public class ThirdClass 
{

	public static void main(String[] args) {
		
		
		FirstClass abc = new FirstClass();  //create object of the class
		
		abc.printValues();
		
		abc.meth2();
		
		System.out.println(abc.name);
		
		File f = new File("");
		
	}
	
}
