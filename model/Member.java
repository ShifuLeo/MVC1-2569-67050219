package model;

public class Member {
    private String id;
    private String name;
    private String role;
    private boolean active;

    public Member(String id, String name, String role, boolean active) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.active = active;
    }

    public void updateRole(String newRole){
        this.role = newRole;
    }

    public boolean isActive(){
        return active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

}