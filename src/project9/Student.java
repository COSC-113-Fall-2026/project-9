package project9;

public class Student extends AcademicProfile {

    String course;
    String learningDifficulties;

    public Student(String studentId, String name, String email,
                   String course, String learningDifficulties) {

        super(studentId, name, email);

        this.course = course;
        this.learningDifficulties = learningDifficulties;
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Learning Difficulties: " + learningDifficulties);
    }
}