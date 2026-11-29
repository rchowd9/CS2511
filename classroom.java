public class Classroom
    {
        private Students [] classRoster;
        private int numberOfStudentsAdded;
        
        public Classroom(int classSize)
        {
            classRoster = new Students [classSize];
            numberOfStudentsAdded = 0;
        }
        
        public void addStudent(Students student1)
        {
            if (numberOfStudentsAdded < classRoster.length)
            {
                classRoster[numberOfStudentsAdded] = student1;
                numberOfStudentsAdded++;
            }
        }
    }
