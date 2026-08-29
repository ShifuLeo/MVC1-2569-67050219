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
        members.put("M01", new Member("M01", "Alice", "Leader", true));
        members.put("M02", new Member("M02", "Bob", "Member", true));
        members.put("M03", new Member("M03", "Charlie", "Treasurer", true));
        members.put("M04", new Member("M04", "David", "Member", true));
        members.put("M05", new Member("M05", "Eve", "Secretary", true));

        requests.add(new ChangeRequest("C01", "M01", "M02", "EDITOR"));
        requests.add(new ChangeRequest("C02", "M02", "M03", "EDITOR"));
        requests.add(new ChangeRequest("C03", "M03", "M04", "EDITOR"));
        requests.add(new ChangeRequest("C04", "M04", "M05", "EDITOR"));

    }

    public void menuControl(){
        boolean menu = true; // ยังคงอยู่ในหน้าเมนู จนกว่าจะกด 0 โดยการเปลี่ยน menu = false
        while (menu) {
            int m = view.menuVeiw();
            switch (m) {
                case 1:
                    view.displayMembers(members.values());
                    break;

                case 2: createRequest();

            
                default:
                    break;
            }
        }

    }

    private void createRequest(){
        view.displayMembers(members.values());
        String requesterId = view.inputPromt("ID Requester : ");
        String targetId = view.inputPromt("ID TargetMember: ");
        String newRole = view.inputPromt("New Role : ");

        Member requester = members.get(requesterId);
        Member target = members.get(targetId);

        if(requester == null || target == null){
            view.showError("Member not found");
            return;
        }

        //R2 ผู้เสนอเป็นสมาชิกเป้าหมายไม่ได้
        if(requesterId.equals(targetId)){
            view.showError("Target must not be Requester");
            return;
        }

        //R2 ผู้ถูกเสนอมีคำขอรอพิจารณาได้ 1 คำขอ
        boolean Pending = false;
        for(ChangeRequest r : requests){
            if(r.getTargetId().equals(targetId) && r.getStatus() == RequestStatus.PENDING){
                Pending = true;
                break;
            }
        }

        if(Pending){
            view.showError("Target already has request");
            return;
        }

        String reqId = String.format("C%02d", requestCounter++);
        ChangeRequest req = new ChangeRequest(reqId, requesterId, targetId, newRole);
        requests.add(req);
        view.showNoti("Requset created success");
    }

    private void cancelRequest(){
        String requestId = view.inputPromt("Enter requestId");
        String reqId = view.inputPromt("Enter RequstId");

        ChangeRequest req = findRequest(reqId);
        if(req == null){
            view.showError("Request Not found");
            return;
        }

        if(!req.getRequesterId().equals(requestId)){
            view.showError("");
        }
        

    }

    private ChangeRequest findRequest(String id){
        for(ChangeRequest r: requests){
            if(r.getId().equals(id)){
                return r;
            }
        }
        return null;
    }


}
