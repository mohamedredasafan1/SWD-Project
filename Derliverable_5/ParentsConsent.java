package domain;
import java.time.LocalDate;


public class ParentsConsent {
    private int consentID;
    private String status;
    private LocalDate date ;
    private LocalDate expiryDate ;
    private String type;
    private Player player;
    private PartnerClub club ;

    public ParentsConsent(Player player,PartnerClub club, String type) {
        this.player =player;
        this.club = club;
        this.type= type;
        this.status ="Active";
        this.date =LocalDate.now();
        this.expiryDate= date.plusYears(1);
    }


    public boolean isActive() {
        return status.equals("Active") && !LocalDate.now().isAfter(expiryDate);}


    public void setConsentID(int consentID) {
        this.consentID = consentID;
    }

    public int getConsentID() {
        return consentID;
    }
    public String getStatus() {
        return status;
    }

    public LocalDate getDate() {
        return date;
    }
    public LocalDate getExpiryDate() {
        return expiryDate;}
    public String getType() {
        return type;}
    public Player getPlayer() {
        return player;
    }
    public PartnerClub getClub() {
        return club;
    }
}