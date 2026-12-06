package project9;

public class Feedback {

    private int rating;
    private String comments;

    public Feedback(int rating,
                    String comments) {

        this.rating = rating;
        this.comments = comments;
    }

    public int getRating() {
        return rating;
    }

    public String getComments() {
        return comments;
    }
}