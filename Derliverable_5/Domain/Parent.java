package domain;

public class Parent{
    private int parentID;
    private String name;
    private String phone;
    private String email;

    public Parent(int parentID,String name,String phone, String email) {
        this.parentID = parentID;
        this.name =name;
        this.phone= phone;
        this.email =email;
    }
    public int getParentID(){
        return parentID ;
    }


    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    
    public String getEmail() {
        return email;
    }


}