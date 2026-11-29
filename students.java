public Students (int id, String name, int numberOfExams)
    {
        this.id = id;
        this.name = name;
        this.examScores = new int [numberOfExams];
        numberOfExamsAdded = 0;
    }
