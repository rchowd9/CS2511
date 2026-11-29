package classFeb20;

public class Student 
{
	
	private String name;
	private int age;
	private double GPA;
	private int schoolYear;
	private int idNumber;
	private String major;
	private boolean transferStudent;
	
	public Student (String name_i, int age_i, double GPA_i, int schoolYear_i, int idN, String major_i, boolean tS)
	{
		name = name_i;
		age = age_i;
		GPA = GPA_i;
		schoolYear = schoolYear_i;
		idNumber = idN;
		major = major_i;
		transferStudent = tS;
	}
}
