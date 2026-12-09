package student;

public class Classroom 
{
		 int numStudents;
		 Student [] roster;
		 int count = 0;
		 
		 public Classroom(int num_i)
		 {
			 numStudents = num_i;
			 roster = new Student[numStudents];
		 }
		 
		 public void addStudent(Student sToAdd)
		 {
			 if (count < numStudents)
			 {
				 roster[count] = sToAdd;
				 count++;
			 }
		 }
		 
		 public void addStudent(String name, int id)
		 {
			 if (count < numStudents)
			 {
				 Student x = new Student (name, id);
				 addStudent(x);
			 }
		 }
}
