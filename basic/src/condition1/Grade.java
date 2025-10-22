package condition1;

public class Grade {
    //method yg dipakai untuk menentukan grade
    public String getGrade(int score) { 
        //Menentukan grade dengan if else
        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 75) {
            grade = "B";
        } else if (score >= 60) {
            grade = "C";
        } else {
            grade = "F";
        }

        return "Grade: " + grade;
        }
}
