package domain;

public class PartnerClub {
    private int clubID;
    private String name;
    private String area;

    public PartnerClub(int clubID,String name,String area) {
        this.clubID =clubID;
        this.name =name;
        this.area = area;
}


public void notifyNewProfile(int playerID) {
        System.out.println("Message to "+ name+ " you can now see player " +playerID);  }


    public int getClubID() {
        return clubID;}
    public String getName() {
        return name;
    }
    public String getArea() {
        return area;
    }

}