package project9;

public class Student extends AcademicProfile {

    private int studentId;
    private String name;
    private String courseNeedHelp;
    private String difficulty;

    public Student() {
    }

    public Student(int studentId,
                   String name,
                   String courseNeedHelp,
                   String difficulty) {

        this.studentId = studentId;
        this.name = name;
        this.courseNeedHelp = courseNeedHelp;
        this.difficulty = difficulty;
    }

    @Override
    public void requestTutoring(String courseName) {

        System.out.println(name
                + " requested tutoring for "
                + courseName);
    }

    public void requestTutoring(
            String courseName,
            String topic) {

        System.out.println(name
                + " requested tutoring for "
                + courseName
                + " about "
                + topic);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
}