package Statics;

public class Classroom {
    private String studentName;
    public static String schoollName = "Escuela Técnica N° 1";

    public Classroom(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public static String getSchoollName() {
        return schoollName;
    }

    public static void setSchoollName(String schoollName) {
        Classroom.schoollName = schoollName;
    }

    public String showInfo() {
        return "Student{" +
                "Name='" + this.getStudentName() + '\'' +
                ", Schooll='" + Classroom.getSchoollName() + '\'' +
                '}';
    }
}
