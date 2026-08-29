package view;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.*;

public class View {
    private Scanner sc = new Scanner(System.in);

    public int menuVeiw(){
        System.out.println("=====Friends Forever Change Request=====");
        System.out.println("1. MemberList");
        System.out.println("2. ChangeRequest");
        System.out.println("3. CancelRequest");
        System.out.println("4. Comment");
        System.out.println("5. SummaryRequest");
        System.out.println("6. Exit");

        System.out.println("Select Menu: ");
        return Integer.parseInt(sc.nextLine());
    }

    public void displayMembers(Collection<Member> members) {
        System.out.println("\n--- รายชื่อสมาชิก ---");
        System.out.printf("%-6s %-15s %-15s %-10s\n", "ID", "ชื่อ", "บทบาทปัจจุบัน", "สถานะ");
        System.out.println("--------------------------------------------------");
        for (Member m : members) {
            System.out.printf("%-6s %-15s %-15s %-10s\n", 
                m.getId(), m.getName(), m.getRole(), (m.isActive() ? "Active" : "Inactive"));
        }
    }

    public void displaySummary(List<ChangeRequest> requests, Map<String, Member> member) {

        System.out.println("\n--- สรุปรายการคำขอแยกตามสถานะ ---");
        for (RequestStatus status : RequestStatus.values()) {
            System.out.println("\n[ สถานะ: " + status + " ]");
            List<ChangeRequest> filtered = requests.stream()
                .filter(r -> r.getStatus() == status)
                .toList();

            if (filtered.isEmpty()) {
                System.out.println("  (ไม่มีคำขอ)");
                continue;
            }

            for (ChangeRequest req : filtered) {
                Member requestMember = member.get(req.getRequesterId());
                Member target = member.get(req.getTargetId());
                System.out.printf("  - คำขอ: %s | ผู้เสนอ: %s | สมาชิกเป้าหมาย: %s\n", 
                    req.getId(), requestMember.getName(), target.getName());
                System.out.printf("    บทบาทใหม่ที่เสนอ: %s | บทบาทปัจจุบัน: %s\n", 
                    req.getNewRole(), target.getRole());
                System.out.printf("    ผลโหวต -> อนุมัติ: %d | ไม่อนุมัติ: %d\n", 
                    req.getApprovedCount(), req.getRejectedCount());

                if (!req.getComment().isEmpty()) {
                    System.out.print("    รายละเอียดการโหวต: ");
                    req.getComment().forEach((voterId, vote) -> {
                        System.out.print(member.get(voterId).getName() + "(" + vote.getComment() + ") ");
                    });
                    System.out.println();
                }
            }
        }

    }
    public void showError(String err){
        System.out.println("Error : " + err);

    }

    public String inputPromt(String msg){
        System.out.println(msg + ": ");
        return sc.nextLine().trim();
    }

    public void showNoti(String msg){
        System.out.println("Notification: " + msg);

    }

}
