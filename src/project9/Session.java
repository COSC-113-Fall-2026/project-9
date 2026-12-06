package project9;

public class Session extends TutoringSession {

    private String sessionId;
    private String studentName;
    private String tutorName;
    private String courseName;
    private String date;
    private String time;
    private String location;
    private boolean attendance;
    private String topicsCovered;
    private String summary;

    public Session() {
    }

    public Session(String sessionId,
                   String studentName,
                   String tutorName,
                   String courseName,
                   String date,
                   String time,
                   String location) {

        this.sessionId = sessionId;
        this.studentName = studentName;
        this.tutorName = tutorName;
        this.courseName = courseName;
        this.date = date;
        this.time = time;
        this.location = location;
    }

    @Override
    public void recordSessionSummary(String summary) {
        this.summary = summary;
    }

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

    public String getLocation() {
        return location;
    }

    public String getSummary() {
        return summary;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public boolean getAttendance() {
        return attendance;
    }

    public String getTopicsCovered() {
        return topicsCovered;
    }

    public void setAttendance(boolean attendance) {
        this.attendance = attendance;
    }

    public void setTopicsCovered(String topicsCovered) {
        this.topicsCovered = topicsCovered;
    }
}
