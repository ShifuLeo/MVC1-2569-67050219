package model;

public class Vote {
    private String voterId;
    private Comment comment;

    public Vote(String voterId, Comment comment) {
        this.voterId = voterId;
        this.comment = comment;
    }

    public String getVoterId() {
        return voterId;
    }

    public Comment getComment() {
        return comment;
    }

    
    
}
