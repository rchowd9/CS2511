	
public void addExamScore (int EScore)
    {
        for (int i = 0; i < examScores.length; i++)
        {
            examScores[i] = EScore;
            numberOfExamsAdded++;
        }
    }
