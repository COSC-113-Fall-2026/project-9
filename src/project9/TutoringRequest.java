package project9;

public class TutoringRequest {
    private String requestId;
    private String studentName;
    private String courseName;
    private String status;
    private boolean isGroupSession;

    //Default Constructors
    public TutoringRequest(){
     this.requestId = "Unknown";
     this.studentName = "Unknown";
     this.courseName = "Unknown";
     this.status = "Pending";
     this.isGroupSession = false;
    }

    // Parameterized constructor
    public TutoringRequest(String requestId, String studentName, String courseName, boolean isGroupSession){
        this.requestId = requestId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.status = "Pending";
        this.isGroupSession = isGroupSession;
    }

    //Encapsulation
    // Getters
    public String getRequestId() {
        return requestId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getStatus() {
        return status;
    }

    public boolean isGroupSession() {
        return isGroupSession;
    }


    //setters
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setGroupSession(boolean groupSession) {
        isGroupSession = groupSession;
    }

    //Method
    public void display() {
        System.out.println("Request an ID: " + requestId + ". Student Name: " + studentName + ". Course Name: " + courseName + ". Group: " + isGroupSession + ". Current Status: " + status);
    }

}
