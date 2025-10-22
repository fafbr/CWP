package identifier;

public class StudentInfo {
    //method yg dipakai untuk memampilkan info Mahasiswa
     public String showStudentInfo(String name, int age, double gpa) {
        // Membuat informasi mahasiswa sesuai format
        String result = "Name: " + name + "\n" +
                        "Age : " + age + "\n" +
                        "GPA : " + gpa + "\n";

        return result;
    }
}
