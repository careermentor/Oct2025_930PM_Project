package firstPackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class FileHandling 
{

	public static void readtextdata() throws Exception 
	{
		//File f = new File("C:\\TestData\\data.txt");  //file connection
		
		FileReader fr = new FileReader("./TestData/data.txt");
			
		int r = fr.read();  //69
		
		while(r!=-1) //true
		{
			System.out.print((char)r);  //E
			
			r = fr.read();
		}
		
		
	}
		
		public static void readprop() throws Exception
		{
			FileReader fr = new FileReader("./TestData/config.properties");
			
			Properties prop = new Properties();
			
			prop.load(fr);
			
			
			System.out.println(prop.get("prog"));
			
			System.out.println(prop.get("automation"));
			
		}
		
	
	
	public static void main(String[] args) throws Exception {
		
		readprop();
		
	}
	
	
}
