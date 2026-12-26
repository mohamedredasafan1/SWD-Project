package domain;
import java.time.LocalDate;
import java.time.Period;

public class Player {
    private int playerID;
    private String name;
    private LocalDate dateOfBirth;
    private String gender;
    private String position;
    private String profileStatus ; 
    private boolean fedCheck;
    private Parent parent; 


    public Player(int playerID,String name, LocalDate dateOfBirth,String gender,String position, String profileStatus,boolean fedCheck, Parent parent) {
        this.playerID =playerID;
        this.name =name;
        this.dateOfBirth =dateOfBirth;
        this.gender = gender;
        this.position =position;
        this.profileStatus = profileStatus;
        this.fedCheck = fedCheck;
        this.parent =parent;
    }
    public boolean isChildOf(int parentID) {
        return parent != null &&parent.getParentID() == parentID;
    }
    public boolean isVerified() {
        return fedCheck;
    }
    public boolean canBeShared(int parentID) {
        return isChildOf(parentID) &&isVerified()&& !profileStatus.equals("Blocked");}


    public boolean isUnder18() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears() < 18;
    }

    public int getAge() {
    return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
    public String getTrack() {
    if (gender.equals("Female")){
        return "Women"; }
    return "Men";
    }
    public int getPlayerID() {
        return playerID;
    }
    public String getName() {
        return name;}

    public String getGender() {
        return gender;}
    public String getPosition() {
        return position;
    }

    public Parent getParent() {
        return parent;
    }



}

