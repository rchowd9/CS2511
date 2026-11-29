package student;

public class GraduatedStudent extends Student 
{
	private int year;
	private double finalGPA;
	
	public GraduatedStudent(String n, int ID, int y, double finGPA)
	{
		super(n, ID);
		year = y;
		finalGPA = finGPA;
	}
	
	public int getYear()
	{
		return year;
	}
	
	public void setYear(int newYear)
	{
		if (year <= 2027)
		{
			year = newYear;
		}
	}
	
	public double getFinalGPA()
	{
		return finalGPA;
	}
	
	public void setFinalGPA(double newGPA)
	{
		if (finalGPA <= 4.0)
		{
			finalGPA = newGPA;
		}
	}
	
	public String toString()
	{
		return (super.toString() + " ," + "year" + year + " ," + "GPA" + finalGPA);
	}
}
