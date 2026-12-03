package project9;

public abstract class PeerTutor extends TutorProfile {
    private String tutorId;
    private String name;
    private String expertise;
    private String availability;
    private String preferredLocation;

    //Default Constructor
    public PeerTutor() {
        this.tutorId = "Unknown";
        this.name = "Unknown";
        this.expertise = "Unknown";
        this.availability = "Unknown";
        this.preferredLocation = "Unknown";
    }

    //Overloaded Constructor
    public PeerTutor(String tutorId, String name) {
        this.tutorId = tutorId;
        this.name = name;
        this.expertise = "General";
        this.availability = "To be Announce";
        this.preferredLocation = "Library";
    }

    //Overloaded Constructor Parameterized
    public PeerTutor(String tutorId, String name, String expertise, String availability, String preferredLocation) {
        this.tutorId = tutorId;
        this.name = name;
        this.expertise = expertise;
        this.availability = availability;
        this.preferredLocation = preferredLocation;
    }

    //Override
    @Override
    public boolean acceptRequest(String requestId) {
        if (requestId != null && !requestId.isEmpty()) {
            System.out.println("Tutor " + this.name + " has accepted request ID: " + requestId);
            return true;
        } else {
            System.out.println("Tutor " + this.name + " has declined the request ID.");
            return false;
        }
    }

    //Getters
    public String getTutorId() {
        return tutorId;
    }

    public String getName() {
        return name;
    }

    public String getExpertise() {
        return expertise;
    }

    public String getAvailability() {
        return availability = availability;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    //Setters
    public void setTutorId(String tutorId) {
        this.tutorId = tutorId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }

    //Method
    @Override
    public void display(){
        System.out.println("Tutor ID: " + tutorId + ". Name: " + name + ". Expertise: " + expertise + ".");
    }

}
