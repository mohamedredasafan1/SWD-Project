package domain;
import java.time.LocalDate;

public class TrialSession {
    private int sessionID; 

    private String location;
    private LocalDate date;
    private String track;           
    private int capacity =20;



    public TrialSession(LocalDate date,String location, String track) {
        this.date = date;
        this.location =location;
        this.track = track;
    }


    public boolean isFull(int invitedPlayers) {
        return invitedPlayers >= capacity;
    }
    public boolean matchesTrack(Player player) {
        if (track.equals("Women")) {
            return player.getGender().equals("Female");
        }
        return player.getGender().equals("Male");
    }
    public boolean canBeConfirmed(boolean hasWelfareOfficer,boolean hasWomensScout) {
        if (!hasWelfareOfficer) {
            return false;
        }
        return track.equals("Men") ||hasWomensScout;
    }



    public void setSessionID(int sessionID){
        this.sessionID =sessionID;
    }
    public int getSessionID(){
        return sessionID;
    }

    public String getLocation(){
        return location;
    }


    public LocalDate getDate(){
        return date;
    }
    public String getTrack(){
        return track;
    }

    public int getCapacity(){
        return capacity;
    }
}
