package domain;
import java.time.LocalDate;


public class TrialInvitation {

    private int invitationID;
    private LocalDate sendingDate;
    private LocalDate deadline;
    private String response;
    private Player player;
    private TrialSession session;

    public TrialInvitation(TrialSession session,Player player, LocalDate deadline) {
        this.session =  session;
        this.player = player;
        this.deadline = deadline;
        this.sendingDate =LocalDate.now();
        this.response ="Pending";
    }



    public boolean isSentToParent(){
    return player.isUnder18();
    }


    public void setInvitationID(int invitationID) {
        this.invitationID = invitationID;
    }
    public int getInvitationID() {
        return invitationID;
    }
    public LocalDate getSendingDate(){
        return sendingDate;
    }
    public LocalDate getDeadline(){
        return deadline;
    }

    public String getResponse() {
        return response;
    }


    public Player getPlayer(){
        return player;
    }

    public TrialSession getSession(){
        return session;
    }
}

