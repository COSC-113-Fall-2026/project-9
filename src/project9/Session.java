package project9;

public abstract class Session extends TutoringSession {
    private String sessionId;
    private String studentName;
    private String tutorName;
    private String courseName;
    private String dateTime;
    private String location;
    private String topicsCovered;
    private String summary;
    private String studentFeedback;
    private boolean attended;

    //Default Constructor
    public Session(){
        this.sessionId = "Unknown";
        this.studentName = "Unknown";
        this.tutorName = "Unknown";
        this.courseName = "Unknown";
        this.dateTime = "Unknown";
        this.location = "Unknown";
        this.topicsCovered = "";
        this.summary = "";
        this.studentFeedback = "";
        this.attended = false;
    }

    //Parameterized Constructor
    public Session(String sessionId, String studentName, String tutorName, String courseName, String dateTime, String location) {
        this.sessionId = sessionId;
        this.studentName = studentName;
        this.tutorName = tutorName;
        this.courseName = courseName;
        this.dateTime = dateTime;
        this.location = location;
        this.attended = false;
        this.topicsCovered = "";
        this.summary = "";
        this.studentFeedback = "";
    }

    //Overriding
    @Override
    public void recordSessionSummary(String summary) {
        this.summary = summary;
        System.out.println("Session summary is saved successfully");
    }

    public void recordAttendanceAndTopics(boolean attended, String topics) {
        this.attended = attended;
        this.topicsCovered = topics;
    }

    //Getters
    public String getSessionId() {
        return sessionId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getTutorName() {
        return tutorName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAttended() {
        return attended;
    }

    public String getTopicsCovered() {
        return topicsCovered;
    }

    public String getSummary() {
        return summary;
    }

    public String getStudentFeedback() {
        return studentFeedback;
    }


    //Setters
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setStudentName (String studentName) {
        this.studentName = studentName;
    }

    public void setTutorName (String tutorName){
        this.tutorName = tutorName;
    }

    public void setCourseName (String courseName) {
        this.courseName = courseName;
    }

    public void setDateTime (String dateTime) {
        this.dateTime = dateTime;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStudentFeedback(String studentFeedback) {
        this.studentFeedback = studentFeedback;
    }

    //Method
    @Override
    public void display() {
        System.out.println("Session ID: " + sessionId + ". Tutor Name: " + tutorName + ". Student Name: " + studentName + ". Course Name: " + courseName + ". Time of date: " + dateTime);
    }

}
