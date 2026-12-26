package domain;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class TrialSession {
    private int sessionID; 

    private String location;
    private LocalDate date;
    private String track;           
    private int capacity =20;
    private String status ="Planned";
    private String welfareOfficer;
    private List<TrialInvitation> invitations= new ArrayList<>();



    public TrialSession(LocalDate date,String location, String track) {
        this.date = date;
        this.location =location;
        this.track = track;
    }



    public boolean isFull() {
        return invitations.size() >= capacity;
    }
    public boolean trackMatches(Player player) {
        return track.equals(player.getTrack());
    }
    public InviteOutcome checkInvite(Player player) {
        if (!trackMatches(player)) {
            return InviteOutcome.TRACK_MISMATCH;
        }
        if (isFull()) {
            return InviteOutcome.SESSION_FULL;
        }
        return InviteOutcome.OK;
    }
    public TrialInvitation invite(Player player, LocalDate responseDeadline) {
        TrialInvitation invitation = new TrialInvitation(this, player, responseDeadline);
        invitations.add(invitation);
        return invitation;
    }
    public void addInvitation(TrialInvitation invitation) {
        invitations.add(invitation);
    }
    public boolean isWomenSession() {
        return track.equals("Women");
    }
    public boolean hasWelfareOfficer() {
        return welfareOfficer != null;
    }
    public ConfirmOutcome checkConfirm(boolean womenScoutAssigned) {
        if (!hasWelfareOfficer()) {
            return ConfirmOutcome.NO_WELFARE_OFFICER; }
        if (isWomenSession()&& !womenScoutAssigned) {
            return ConfirmOutcome.NO_WOMEN_SCOUT;
        }
        return ConfirmOutcome.CONFIRMED;
    }


    public void confirm() {
        status ="Confirmed";
    }
    public void assignWelfareOfficer(String officerName) {
        welfareOfficer = officerName; }
    public String getWelfareOfficer() {
        return welfareOfficer;
    }


    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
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
