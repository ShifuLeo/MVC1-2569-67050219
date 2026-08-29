package model;

public class Vote {
    private String requestId;
    private String memberId;
    private Comment comment;

    public Vote(String voterId,String memberId, Comment comment) {
        this.requestId = voterId;
        this.memberId = memberId;
        this.comment = comment;
    }

    public String getRequestId() {
        return requestId;
    }

    public Comment getComment() {
        return comment;
    }

    public String getMemberId() {
        return memberId;
    }

    
}
