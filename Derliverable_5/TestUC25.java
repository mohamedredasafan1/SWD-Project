package test;

import domain.ForeignAccessController;
import domain.PartnerClub;
import java.util.List;

// Run with: parentID playerID (a real parent and child in the database).
// Adds one consent record for that child.
public class TestUC25 {
    public static void main(String[] args) throws Exception {
        int parentID = Integer.parseInt(args[0]);
        int playerID = Integer.parseInt(args[1]);
        ForeignAccessController c = new ForeignAccessController();

        check("Wrong parent is refused", c.openShare(-1, playerID) == null);
        check("Unknown player is refused", c.openShare(parentID, -1) == null);

        List<PartnerClub> clubs = c.openShare(parentID, playerID);
        check("Real parent sees clubs", clubs != null && !clubs.isEmpty());

        c.chooseClub(clubs.get(0).getClubID());
        c.cancel();
        try {
            c.confirm();
            check("Cancel saves nothing", false);
        } catch (IllegalStateException e) {
            check("Cancel saves nothing", true);
        }

        c.chooseClub(clubs.get(0).getClubID());
        check("Confirm saves consent", c.confirm().equals(clubs.get(0).getName()));
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) System.exit(1);
    }
}
