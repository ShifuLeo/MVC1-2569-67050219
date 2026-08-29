package controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.*;
import view.*;

public class RequestController {
    private Map<String, Member> members = new LinkedHashMap<>();
    private List<ChangeRequest> requests = new ArrayList<>();
    private View view;
    private int requestCounter = 1;

    public RequestController(View view) {
        this.view = view;
        seed_data();
    }

    private void seed_data() {

        members.put("M01", new Member("M01", "Alice", "ACTOR", true));
        members.put("M02", new Member("M02", "Bob", "WRITER", true));
        members.put("M03", new Member("M03", "Charlie", "EDITOR", true));
        members.put("M04", new Member("M04", "David", "CAMERAMAN", true));
        members.put("M05", new Member("M05", "Eve", "DIRECTOR", true));

        ChangeRequest c01 = new ChangeRequest("C01", "M01", "M02", "EDITOR");
        ChangeRequest c02 = new ChangeRequest("C02", "M02", "M03", "CREATOR");
        ChangeRequest c03 = new ChangeRequest("C03", "M03", "M04", "EDITOR");
        ChangeRequest c04 = new ChangeRequest("C04", "M04", "M05", "PRODUCER");

        c01.getComment().put("M03", new Vote("C01", "M03", Comment.APPROVE));
        c02.getComment().put("M04", new Vote("C02", "M04", Comment.REJECT));
        c04.getComment().put("M04", new Vote("C04", "M01", Comment.APPROVE));
        requests.add(c01);
        requests.add(c02);
        requests.add(c03);
        requests.add(c04);
    }

    public void menuControl() {
        boolean menu = true;
        while (menu) {
            int m = view.menuVeiw();
            switch (m) {
                case 1:
                    view.displayMembers(members.values());
                    break;

                case 2:
                    createRequest();
                    break;

                case 3:
                    cancelRequest();
                    break;

                case 4:
                    comment();
                    break;
                case 5:
                    view.displaySummary(requests, members);
                    break;
                case 6:
                    view.showMessage("Exit");
                    menu = false;

                default:
                    view.showMessage("Invalid Input");
                    break;
            }
        }

    }

    // R2 Create Change role request
    private void createRequest() {
        view.displayMembers(members.values());
        String requesterId = view.inputPromt("ID Requester");
        String targetId = view.inputPromt("ID TargetMember");
        String newRole = view.inputPromt("New Role");

        Member requester = members.get(requesterId);
        Member target = members.get(targetId);

        if (requester == null || target == null) {
            view.showMessage("Member not found");
            return;
        }

        // R2 Target must not be Requester
        if (requesterId.equals(targetId)) {
            view.showMessage("Target must not be Requester");
            return;
        }

        // R2 1 Target 1 request pending
        boolean Pending = false;
        for (ChangeRequest r : requests) {
            if (r.getTargetId().equals(targetId) && r.getStatus() == RequestStatus.PENDING) {
                Pending = true;
                break;
            }
        }

        if (Pending) {
            view.showMessage("Target already has request");
            return;
        }

        String reqId = String.format("C%02d", requestCounter++);
        ChangeRequest req = new ChangeRequest(reqId, requesterId, targetId, newRole);
        requests.add(req);
        view.showMessage("Requset created success Request Status is " + req.getStatus());
    }

    // R5
    private void cancelRequest() {
        String requesterId = view.inputPromt("Enter requestId");
        String reqId = view.inputPromt("Enter RequstId");

        ChangeRequest req = findRequest(reqId);
        if (req == null) {
            view.showMessage("Request Not found");
            return;
        }
        // cancel request by reqeuster
        if (!req.getRequesterId().equals(requesterId)) {
            view.showMessage("You cannot cancel this request");
            return;
        }
        // Status must be PENDING
        if (req.getStatus() != RequestStatus.PENDING) {
            view.showMessage("You cannot cancel this request");
            return;
        }

        if (!req.getComment().isEmpty()) {
            view.showMessage("You cannot cancel this request");
            return;
        }

        req.setStatus(RequestStatus.CANCCELLED);
        view.showMessage("Cancel " + reqId + " Successfully");

    }

    private ChangeRequest findRequest(String id) {
        for (ChangeRequest r : requests) {
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }

    private void comment() {
        String voterId = view.inputPromt("VoterId");
        Member voter = members.get(voterId);

        if (voter == null || !voter.isActive()) {
            view.showMessage("Onnly Active Member");
            return;
        }

        String reqId = view.inputPromt("RequestId");
        ChangeRequest req = findRequest(reqId);

        if (req == null) {
            view.showMessage("Request Not Found");
            return;
        }

        if (req.getStatus() != RequestStatus.PENDING) {
            view.showMessage("This request already completed");
            return;
        }

        // R3 requester and Target can not vote
        if (voterId.equals(req.getRequesterId()) || voterId.equals(req.getTargetId())) {
            view.showMessage("You cant vote");
            return;
        }
        // R3 1 vote per member
        if (req.getComment().containsKey(voterId)) {
            view.showMessage("You already voted");
            return;
        }

        String voteInput = view.inputPromt("comment (1: Approve / 2: Reject)");
        Comment type;
        if ("1".equals(voteInput)) {
            type = Comment.APPROVE;
        } else if ("2".equals(voteInput)) {
            type = Comment.REJECT;
        } else {
            view.showMessage("Invalid input");
            return;
        }
        req.getComment().put(voterId, new Vote(voterId,voter.getId(), type));
        view.showMessage("Vote Successfully");

        evaluateRequestStatus(req);
    }

    // R4 Appove/Reject >=2
    private void evaluateRequestStatus(ChangeRequest req) {
        if (req.getApprovedCount() >= 2) {
            req.setStatus(RequestStatus.APPROVED);
            Member target = members.get(req.getTargetId());
            target.setRole(req.getNewRole());
            view.showMessage("Requset " + req.getId() + " Aprroved");
        }

        else if (req.getRejectedCount() >= 2) {
            req.setStatus(RequestStatus.REJECTED);
            view.showMessage("Requset " + req.getId() + " Rejected");
        }
    }

}
