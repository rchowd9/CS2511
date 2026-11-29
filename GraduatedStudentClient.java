package student;

public class GraduatedStudentClient 
{

	public static void main(String[] args) 
	{
		GraduatedStudent Gojo = new GraduatedStudent("Johan", 700234, 2023, 3.55);
		
		if (Gojo instanceof Student)
		{
			System.out.println("This object is an instance of the Student class");
		}
		else
		{
			System.out.println("This object is not an instance of the Student class");
		}

	}

}
