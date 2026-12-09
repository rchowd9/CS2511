package student;

public class Student 
{
	private String name;
	private int id;
	
	public Student (String name, int id)
	{
		this.name = name;
		this.id = id;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String n)
	{
		name = n;
	}
	
	public int getId()
	{
		return id;
	}
	
	public void setId(int newId)
	{
		if (id >= 700000)
		{
			id = newId;
		}
	}
}
