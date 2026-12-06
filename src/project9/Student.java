package project9;

public class Student extends AcademicProfile {

    private String studentId;
    private String name;
    private String courseNeedHelp;
    private String learningDifficulty;

    public Student() {
    }

    public Student(String studentId,
                   String name,
                   String courseNeedHelp,
                   String learningDifficulty) {

        this.studentId = studentId;
        this.name = name;
        this.courseNeedHelp = courseNeedHelp;
        this.learningDifficulty = learningDifficulty;
    }

    @Override
    public void requestTutoring(String courseName) {
        System.out.println(name +
                " requested tutoring for "
                + courseName);
    }

    public void requestTutoring(
            String courseName,
            String tutorName) {

        System.out.println(
                name +
                        " requested "
                        + courseName +
                        " with " +
                        tutorName);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getCourseNeedHelp() {
        return courseNeedHelp;
    }

    public String getLearningDifficulty() {
        return learningDifficulty;
    }

    public void setCourseNeedHelp(String courseNeedHelp) {
        this.courseNeedHelp = courseNeedHelp;
    }

    public void setLearningDifficulty(String learningDifficulty) {
        this.learningDifficulty = learningDifficulty;
    }

    public boolean searchCourse(String courseName) {
        return courseNeedHelp.equals(courseName);
    }
}