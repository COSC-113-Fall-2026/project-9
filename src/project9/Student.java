package project9;

public class Student {

    String course;
    String learningDifficulties;
    String studentId;
    String name;
    String email;
     public Student(String studentId, String name, String email,
                   String course, String learningDifficulties) {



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