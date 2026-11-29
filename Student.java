

public class Student extends Object {
	private String name;
	public int id;
	Student(String name_i, int id)
	{
		//showing the two ways of doing it with this and without
		name=name_i;
		this.id=id;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id>=700000 && id<=700999)
		{
			this.id = id;
		}
	}
	
	@Override 
	public String toString()
	{
		return ("name:"+name+"\n id:"+id);
	}
	@Override
  public boolean equals(Object o)
  {
    if(o instanceof Student)
    {
      Student s = (Student) o;
      if(s.getId()==this.getId())
      {
        return true;
      }
    }
    return false;
  }
	
	
}
