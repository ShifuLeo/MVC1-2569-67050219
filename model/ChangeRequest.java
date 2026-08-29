package model;
import java.util.LinkedHashMap;
import java.util.Map;
import model.RequestStatus;

public class ChangeRequest {
    private String id;
    private String requesterId;
    private String targetId;
    private String newRole;
    private RequestStatus status;
    private Map<String , Vote> comments;


    public ChangeRequest(String id, String requesterId, String targetId, String newRole) {
        this.id = id;
        this.requesterId = requesterId;
        this.targetId = targetId;
        this.newRole = newRole;
        this.status = RequestStatus.PENDING;
        this.comments = new LinkedHashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getRequesterId() {
        return requesterId;
    }

    public String getTargetId() {
        return targetId;
    }

    public String getNewRole() {
        return newRole;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public Map<String,Vote> getComment(){
        return comments;
    }
    
    public int getApprovedCount(){
        int cnt = 0;
        for (Vote c : comments.values()){
            if(c.getComment() == Comment.APPROVE){
                cnt++;
            }
        }
        return cnt;
    }

    public int getRejectedCount(){
        int cnt = 0;
        for (Vote c : comments.values()){
            if(c.getComment() == Comment.REJECT){
                cnt++;
            }
        }
        return cnt;
    }


}
