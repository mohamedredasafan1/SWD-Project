package domain;

import dataaccess.ConsentDA;
import dataaccess.PartnerClubDA;
import dataaccess.PlayerDA;
import java.sql.SQLException;
import java.util.List;

public class ForeignAccessController {
    private final PlayerDA playerDA = new PlayerDA();
    private final PartnerClubDA partnerClubDA = new PartnerClubDA();
    private final ConsentDA consentDA = new ConsentDA();

    private Player player;      // child being shared
    private PartnerClub club;   // chosen club

    /** Returns the partner clubs, or null if this profile cannot be shared. */
    public List<PartnerClub> openShare(int parentID, int playerID) throws SQLException {
        club = null;
        player = playerDA.findByID(playerID);
        if (player == null || !player.canBeShared(parentID)) {
            player = null;
            return null;
        }
        return partnerClubDA.findAll();
    }

    public PartnerClub chooseClub(int clubID) throws SQLException {
        club = partnerClubDA.findByID(clubID);
        return club;
    }

    /** Saves the consent, tells the club, and returns the club name. */
    public String confirm() throws SQLException {
        if (player == null || club == null) {
            throw new IllegalStateException("Choose a child and a club first.");
        }
        ParentsConsent consent = new ParentsConsent(player, club, "foreignAccess");
        consentDA.save(consent);
        club.notifyNewProfile(player.getPlayerID());
        String name = club.getName();
        club = null;
        return name;
    }

    public void cancel() {
        club = null;
    }

    public String getChildName() {
        return player == null ? "" : player.getName();
    }
}
