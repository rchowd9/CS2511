public class Programming2Grade 
{
    // Private variables
    private double test1Grade;
    private double test2Grade;
    private double test3Grade;
    private double finalExamGrade;
    private double homeworkProjectsGrade;
    private double tpsGrade;

    // Constructor
    public Programming2Grade(double test1Grade, double test2Grade, double test3Grade,
                             double finalExamGrade, double homeworkProjectsGrade, double tpsGrade) 
    {
        this.test1Grade = test1Grade;
        this.test2Grade = test2Grade;
        this.test3Grade = test3Grade;
        this.finalExamGrade = finalExamGrade;
        this.homeworkProjectsGrade = homeworkProjectsGrade;
        this.tpsGrade = tpsGrade;
    }

    // Getters and setters
    public double getTest1Grade() 
    {
        return test1Grade;
    }

    public void setTest1Grade(double test1Grade) 
    {
        this.test1Grade = test1Grade;
    }

    public double getTest2Grade() 
    {
        return test2Grade;
    }

    public void setTest2Grade(double test2Grade) 
    {
        this.test2Grade = test2Grade;
    }

    public double getTest3Grade() 
    {
        return test3Grade;
    }

    public void setTest3Grade(double test3Grade) 
    {
        this.test3Grade = test3Grade;
    }

    public double getFinalExamGrade() 
    {
        return finalExamGrade;
    }

    public void setFinalExamGrade(double finalExamGrade) 
    {
        this.finalExamGrade = finalExamGrade;
    }

    public double getHomeworkProjectsGrade() 
    {
        return homeworkProjectsGrade;
    }

    public void setHomeworkProjectsGrade(double homeworkProjectsGrade) 
    {
        this.homeworkProjectsGrade = homeworkProjectsGrade;
    }

    public double getTpsGrade() 
    {
        return tpsGrade;
    }

    public void setTpsGrade(double tpsGrade) 
    {
        this.tpsGrade = tpsGrade;
    }

    // Calculate grade method
    public double calculateGrade() 
    {
        double testAverage = (test1Grade + test2Grade + test3Grade) / 3;
        double overallGrade = (testAverage * 0.6) + (finalExamGrade * 0.2) +
                (homeworkProjectsGrade * 0.1) + (tpsGrade * 0.1);
        return overallGrade;
    }
}
