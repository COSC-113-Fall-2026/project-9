package project9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[50];
        PeerTutor[] tutors = new PeerTutor[50];
        TutoringRequest[] requests = new TutoringRequest[50];
        Session[] sessions = new Session[50];
        Feedback[] feedbacks = new Feedback[50];

        int studentCount = FileManager.loadStudents(students);
        int tutorCount = FileManager.loadTutors(tutors);
        int requestCount = FileManager.loadRequests(requests);
        int sessionCount = FileManager.loadSessions(sessions);
        int feedbackCount = FileManager.loadFeedback(feedbacks);

        Coordinator coordinator = new Coordinator("C101", "Ms. Johnson");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Student  2.Tutor  3.Coordinator  4.New Student  0.Exit");
            int choice = scanner.nextInt();
            if (choice == 0) break;

            if (choice == 1) {
                System.out.print("Student ID: ");
                String id = scanner.next();
                for (int i = 0; i < studentCount; i++) {
                    if (students[i].getStudentId().equals(id)) {
                        System.out.println("1.View Tutors  2.Request Tutoring  3.My Sessions  4.Feedback");
                        int option = scanner.nextInt();
                        if (option == 1) {
                            for (int j = 0; j < tutorCount; j++) {
                                tutors[j].display();
                            }
                        } else if (option == 2) {
                            System.out.print("Course: ");
                            String course = scanner.next();
                            boolean duplicate = false;
                            for (int j = 0; j < requestCount; j++) {
                                if (requests[j].getStudentName().equals(students[i].getName()) &&
                                        requests[j].getCourseName().equals(course)) {
                                    duplicate = true;
                                }
                            }
                            if (duplicate) {
                                System.out.println("Already requested!");
                                break;
                            }
                            AcademicProfile profile = students[i];
                            profile.requestTutoring(course);

                            String requestId = "REQ" + (requestCount + 1);
                            requests[requestCount] = new TutoringRequest(requestId, students[i].getName(), course, false);
                            requestCount++;
                            FileManager.saveRequests(requests, requestCount);
                        } else if (option == 3) {
                            for (int j = 0; j < sessionCount; j++) {
                                if (sessions[j].getStudentName().equals(students[i].getName())) {
                                    System.out.println(sessions[j].getSessionId() + " " + sessions[j].getCourseName() + " " + sessions[j].getDate());
                                }
                            }
                        } else if (option == 4) {
                            System.out.print("Rating (1-5): ");
                            int rating = scanner.nextInt();
                            System.out.print("Comment (use_underscores): ");
                            String comment = scanner.next();

                            feedbacks[feedbackCount] = new Feedback(rating, comment);
                            feedbackCount++;
                            FileManager.saveFeedback(feedbacks, feedbackCount);
                        }
                    }
                }
            } else if (choice == 2) {
                System.out.print("Tutor ID: ");
                String id = scanner.next();
                for (int i = 0; i < tutorCount; i++) {
                    if (tutors[i].getTutorId().equals(id)) {
                        System.out.println("1.Requests  2.Accept Request  3.Session Summary");
                        int option = scanner.nextInt();
                        if (option == 1) {
                            for (int j = 0; j < requestCount; j++) {
                                requests[j].display();
                            }
                        } else if (option == 2) {
                            System.out.print("Request ID: ");
                            String requestId = scanner.next();
                            for (int j = 0; j < requestCount; j++) {
                                if (requests[j].getRequestId().equals(requestId)) {
                                    System.out.print("Date: ");
                                    String date = scanner.next();
                                    System.out.print("Time: ");
                                    String time = scanner.next();

                                    boolean overlap = false;
                                    for (int k = 0; k < sessionCount; k++) {
                                        if (sessions[k].getDate().equals(date) && sessions[k].getTime().equals(time)) {
                                            overlap = true;
                                        }
                                    }
                                    if (overlap) {
                                        System.out.println("Time conflict!");
                                        break;
                                    }

                                    TutorProfile tutorProfile = tutors[i];
                                    if (tutorProfile.acceptRequest(requestId)) {
                                        requests[j].setStatus("Accepted");
                                        String sessionId = "SES" + (sessionCount + 1);
                                        sessions[sessionCount] = new Session(sessionId, requests[j].getStudentName(),
                                                tutors[i].getName(), requests[j].getCourseName(), date, time, tutors[i].getPreferredLocation());
                                        sessionCount++;
                                        FileManager.saveRequests(requests, requestCount);
                                        FileManager.saveSessions(sessions, sessionCount);
                                    }
                                }
                            }
                        } else if (option == 3) {
                            System.out.print("Session ID: ");
                            String sessionId = scanner.next();
                            for (int j = 0; j < sessionCount; j++) {
                                if (sessions[j].getSessionId().equals(sessionId)) {
                                    sessions[j].setAttendance(true);
                                    System.out.print("Summary (use_underscores): ");
                                    String summary = scanner.next();

                                    TutoringSession session = sessions[j];
                                    session.recordSessionSummary(summary);
                                    FileManager.saveSessions(sessions, sessionCount);
                                }
                            }
                        }
                    }
                }
            } else if (choice == 3) {
                System.out.println("1.Register Tutor  2.Assign Tutor  3.View Feedback");
                int option = scanner.nextInt();
                if (option == 1) {
                    System.out.print("Tutor ID: ");
                    String id = scanner.next();
                    System.out.print("Name: ");
                    String name = scanner.next();
                    System.out.print("Expertise: ");
                    String expertise = scanner.next();
                    System.out.print("Availability: ");
                    String availability = scanner.next();
                    System.out.print("Location: ");
                    String location = scanner.next();

                    PeerTutor newTutor = new PeerTutor(id, name, expertise, availability, location);
                    tutorCount = coordinator.registerTutor(newTutor, tutors, tutorCount);
                    FileManager.saveTutors(tutors, tutorCount);
                } else if (option == 2 && requestCount > 0 && tutorCount > 0) {
                    coordinator.assignTutor(requests[0], tutors[0]);
                    FileManager.saveRequests(requests, requestCount);
                } else if (option == 3) {
                    for (int i = 0; i < feedbackCount; i++) {
                        System.out.println(feedbacks[i].getRating() + " - " + feedbacks[i].getComments());
                    }
                }
            } else if (choice == 4) {
                System.out.print("Student ID: ");
                String id = scanner.next();
                System.out.print("Name: ");
                String name = scanner.next();
                System.out.print("Course: ");
                String course = scanner.next();
                System.out.print("Difficulty: ");
                String difficulty = scanner.next();

                students[studentCount] = new Student(id, name, course, difficulty);
                studentCount++;
                FileManager.saveStudents(students, studentCount);
            }
        }
        scanner.close();
    }
}
