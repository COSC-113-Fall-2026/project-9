package project9;

import java.io.*;
import java.util.Scanner;

public class FileManager {

    public static int loadStudents(Student[] students) {
        int count = 0;
        try {
            Scanner scanner = new Scanner(new File("academic-profiles.txt"));
            while (scanner.hasNext() && count < students.length) {
                String id = scanner.next();
                if (!scanner.hasNext()) break;
                String name = scanner.next();
                if (!scanner.hasNext()) break;
                String course = scanner.next();
                if (!scanner.hasNext()) break;
                String difficulty = scanner.next();

                students[count] = new Student(id, name, course, difficulty);
                count++;
            }
            scanner.close();
        } catch (IOException error) {
            System.out.println("Error loading students.");
        }
        return count;
    }


    public static void saveStudents(Student[] students, int count) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("academic-profiles.txt"));
            for (int i = 0; i < count; i++) {
                writer.println(students[i].getStudentId() + " " +
                        students[i].getName() + " " +
                        students[i].getCourseNeedHelp() + " " +
                        students[i].getLearningDifficulty());
            }
            writer.close();
        } catch (IOException error) {
            System.out.println("Error saving students.");
        }
    }

    public static int loadTutors(PeerTutor[] tutors) {
        int count = 0;
        try {
            Scanner scanner = new Scanner(new File("tutors.txt"));
            while (scanner.hasNext() && count < tutors.length) {
                String id = scanner.next();
                if (!scanner.hasNext()) break;
                String name = scanner.next();
                if (!scanner.hasNext()) break;
                String expertise = scanner.next();
                if (!scanner.hasNext()) break;
                String availability = scanner.next();
                if (!scanner.hasNext()) break;
                String location = scanner.next();

                tutors[count] = new PeerTutor(id, name, expertise, availability, location);
                count++;
            }
            scanner.close();
        } catch (IOException error) {
            System.out.println("Error loading tutors.");
        }
        return count;
    }


    public static void saveTutors(PeerTutor[] tutors, int count) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("tutors.txt"));
            for (int i = 0; i < count; i++) {
                writer.println(tutors[i].getTutorId() + " " +
                        tutors[i].getName() + " " +
                        tutors[i].getExpertise() + " " +
                        tutors[i].getAvailability() + " " +
                        tutors[i].getPreferredLocation());
            }
            writer.close();
        } catch (IOException error) {
            System.out.println("Error saving tutors.");
        }
    }

    public static int loadRequests(TutoringRequest[] requests) {
        int count = 0;
        try {
            Scanner scanner = new Scanner(new File("tutoring-requests.txt"));
            while (scanner.hasNext() && count < requests.length) {
                String requestId = scanner.next();
                if (!scanner.hasNext()) break;
                String studentName = scanner.next();
                if (!scanner.hasNext()) break;
                String courseName = scanner.next();
                if (!scanner.hasNextBoolean()) break;
                boolean isGroup = scanner.nextBoolean();
                if (!scanner.hasNext()) break;
                String status = scanner.next();

                requests[count] = new TutoringRequest(requestId, studentName, courseName, isGroup);
                requests[count].setStatus(status);
                count++;
            }
            scanner.close();
        } catch (IOException error) {
            System.out.println("Error loading requests.");
        }
        return count;
    }


    public static void saveRequests(TutoringRequest[] requests, int count) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("tutoring-requests.txt"));
            for (int i = 0; i < count; i++) {
                writer.println(requests[i].getRequestId() + " " +
                        requests[i].getStudentName() + " " +
                        requests[i].getCourseName() + " " +
                        requests[i].isGroupSession() + " " +
                        requests[i].getStatus());
            }
            writer.close();
        } catch (IOException error) {
            System.out.println("Error saving requests.");
        }
    }

    public static int loadSessions(Session[] sessions) {
        int count = 0;
        try {
            Scanner scanner = new Scanner(new File("sessions.txt"));
            while (scanner.hasNext() && count < sessions.length) {
                String sessionId = scanner.next();
                if (!scanner.hasNext()) break;
                String studentName = scanner.next();
                if (!scanner.hasNext()) break;
                String tutorName = scanner.next();
                if (!scanner.hasNext()) break;
                String courseName = scanner.next();
                if (!scanner.hasNext()) break;
                String date = scanner.next();
                if (!scanner.hasNext()) break;
                String time = scanner.next();
                if (!scanner.hasNext()) break;
                String location = scanner.next();
                if (!scanner.hasNextBoolean()) break;
                boolean attendance = scanner.nextBoolean();
                if (!scanner.hasNext()) break;
                String summary = scanner.next();

                sessions[count] = new Session(sessionId, studentName, tutorName, courseName, date, time, location);
                sessions[count].setAttendance(attendance);
                sessions[count].recordSessionSummary(summary);
                count++;
            }
            scanner.close();
        } catch (IOException error) {
            System.out.println("Error loading sessions.");
        }
        return count;
    }

    public static void saveSessions(Session[] sessions, int count) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("sessions.txt"));
            for (int i = 0; i < count; i++) {
                writer.println(sessions[i].getSessionId() + " " +
                        sessions[i].getStudentName() + " " +
                        sessions[i].getTutorName() + " " +
                        sessions[i].getCourseName() + " " +
                        sessions[i].getDate() + " " +
                        sessions[i].getTime() + " " +
                        sessions[i].getLocation() + " " +
                        sessions[i].getAttendance() + " " +
                        sessions[i].getSummary());
            }
            writer.close();
        } catch (IOException error) {
            System.out.println("Error saving sessions.");
        }
    }

    public static int loadFeedback(Feedback[] feedbacks) {
        int count = 0;
        try {
            Scanner scanner = new Scanner(new File("feedback.txt"));
            while (scanner.hasNext() && count < feedbacks.length) {
                if (!scanner.hasNextInt()) break;
                int rating = scanner.nextInt();
                if (!scanner.hasNext()) break;
                String comment = scanner.next();

                feedbacks[count] = new Feedback(rating, comment);
                count++;
            }
            scanner.close();
        } catch (IOException error) {
            System.out.println("Error loading feedback.");
        }
        return count;
    }

    public static void saveFeedback(Feedback[] feedbacks, int count) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("feedback.txt"));
            for (int i = 0; i < count; i++) {
                writer.println(feedbacks[i].getRating() + " " + feedbacks[i].getComments());
            }
            writer.close();
        } catch (IOException error) {
            System.out.println("Error saving feedback.");
        }
    }


}
