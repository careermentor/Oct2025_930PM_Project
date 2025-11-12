package oopsConcept;

public class DemoEncaps 
{

	private int age = 40;
	
	private String name = "john";
	
	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public static void main(String[] args)
	{
		DemoEncaps de = new DemoEncaps();
		System.out.println(de.getAge());
		System.out.println(de.getName());
	}

	public int getAge()
	{
		return age;
	}

	public void setAge(int age) 
	{
		this.age = age;
	}
	
}
