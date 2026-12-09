package student;

public class ClassroomClient 
{

	public static void main(String[] args) 
	{
		 Classroom classroom = new Classroom(3);
		 Student student1 = new Student("John", 700455);
	     Student student2 = new Student("Alice", 700123);
	     classroom.addStudent(student1);
	     classroom.addStudent(student2);
	     classroom.addStudent("Moriarty", 3);
	     classroom.addStudent("Rias", 4);
	     classroom.addStudent("Rudeus", 5);
	     System.out.println("Classroom Roster:");
	        for (int i = 0; i < classroom.count; i++) 
	        {
	            System.out.println("Name: " + classroom.roster[i].getName() + ", ID: " + classroom.roster[i].getId());
	        }

	}

}
