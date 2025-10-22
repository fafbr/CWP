package condition2;

public class GradeNested {
    //Method menggunakan Nested-If
    public String getGradeInfo(String subject, int score) {
        String grade;
        String result;

        //Mengecek apakah mata pelajaran Math atau English
        if (subject.equals("Math")) {
            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else {
                grade = "F";
            }
            result = "Subject: Math, Grade: " + grade;
        } else if (subject.equals("English")) {
            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else if (score >= 60) {
                grade = "C";
            } else {
                grade = "F";
            }
            result = "Subject: English, Grade: " + grade;
        //Jika bukan mata pelajaran Math ataupun English
        } else {
            result = "Subject: Unknown, Grade: N/A";
        }

        return result;
    }
}
