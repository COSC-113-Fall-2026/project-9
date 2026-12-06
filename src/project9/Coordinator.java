package project9;

public class Coordinator {
    private String coordinatorId;
    private String name;

    // Default Constructor
    public Coordinator() {
        this.coordinatorId = "Unknown";
        this.name = "Unknown";
    }

    // Parameterized Constructor
    public Coordinator(String coordinatorId, String name) {
        this.coordinatorId = coordinatorId;
        this.name = name;
    }

    // Getters
    public String getCoordinatorId() {
        return coordinatorId;
    }

    public String getName() {
        return name;
    }

    // Setters
    public void setCoordinatorId(String coordinatorId) {
        this.coordinatorId = coordinatorId;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Business Logic Method
    public int registerTutor(PeerTutor newtutor, PeerTutor[] tutorArray, int currentTutorCount) {
        if (currentTutorCount < tutorArray.length) {
            tutorArray[currentTutorCount] = newtutor;
            System.out.println("Success for Tutor " + newtutor.getName() + " registered by Coordinator " + this.name);
            return currentTutorCount + 1;
        } else {
            System.out.println("Fail to register tutor.");
            return currentTutorCount;
        }
    }

    public void assignTutor(TutoringRequest request, PeerTutor tutor) {
        if (request.getStatus().equals("Pending")) {
            request.setStatus("Assigned");
            System.out.println("Coordinator assigned Tutor " + tutor.getName() + " to request " + request.getRequestId());
        } else {
            System.out.println("Cannot assign when request is already " + request.getStatus());
        }
    }
}
