package view;

import domain.ForeignAccessController;
import domain.PartnerClub;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;

public class ForeignAccessView extends JFrame {
    private static final Color GREEN = new Color(27, 126, 90);

    private final ForeignAccessController controller = new ForeignAccessController();
    private final int parentID;
    private final int playerID;

    public ForeignAccessView(int parentID, int playerID) {
        super("Golden Boot - Foreign Club Access");
        this.parentID = parentID;
        this.playerID = playerID;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);
        showProfile();
    }

    // Screen 1: child profile
    private void showProfile() {
        JPanel p = page("Child Profile");
        JButton share = button("Share with a foreign club");
        share.addActionListener(e -> openShare());
        p.add(share);
        show(p);
    }

    // Screen 2: choose a partner club
    private void openShare() {
        try {
            List<PartnerClub> clubs = controller.openShare(parentID, playerID);
            if (clubs == null) {
                showErrorMessage("This profile cannot be shared.");
                return;
            }
            JPanel p = page("Choose a partner club");
            p.add(new JLabel("Who can view " + controller.getChildName() + "'s profile?"));

            ButtonGroup group = new ButtonGroup();
            for (PartnerClub c : clubs) {
                JRadioButton option = new JRadioButton(c.getName());
                option.setActionCommand(String.valueOf(c.getClubID()));
                group.add(option);
                p.add(option);
            }

            JButton next = button("Continue");
            next.addActionListener(e -> {
                if (group.getSelection() == null) {
                    showErrorMessage("Please choose a club.");
                } else {
                    askConfirmation(Integer.parseInt(group.getSelection().getActionCommand()));
                }
            });
            JButton back = new JButton("Cancel");
            back.addActionListener(e -> showProfile());
            p.add(next);
            p.add(back);
            show(p);
        } catch (SQLException ex) {
            showErrorMessage("Database error: " + ex.getMessage());
        }
    }

    // Screen 3: confirm, then Screen 4: saved
    private void askConfirmation(int clubID) {
        try {
            PartnerClub club = controller.chooseClub(clubID);
            if (club == null) {
                showErrorMessage("Club not found.");
                return;
            }
            Object[] options = {"Allow access", "Cancel"};
            int answer = JOptionPane.showOptionDialog(this,
                "Allow " + club.getName() + " to view " + controller.getChildName() + "'s profile?\n"
                    + "They will not see the full name, contact details or exact location.",
                "Confirm permission", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, options, options[1]);
            if (answer == 0) {
                showSaved(controller.confirm());
            } else {
                controller.cancel();
            }
        } catch (SQLException ex) {
            showErrorMessage("Database error: " + ex.getMessage());
        }
    }

    private void showSaved(String clubName) {
        JPanel p = page("Permission saved");
        p.add(new JLabel(clubName + " can now view the profile."));
        JButton done = button("Done");
        done.addActionListener(e -> showProfile());
        JButton again = new JButton("Share with another club");
        again.addActionListener(e -> openShare());
        p.add(done);
        p.add(again);
        show(p);
    }

    private JPanel page(String title) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        JLabel heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
        p.add(heading);
        p.add(Box.createVerticalStrut(16));
        return p;
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(GREEN);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorderPainted(false);
        return b;
    }

    private void show(JPanel p) {
        setContentPane(new JScrollPane(p));
        revalidate();
        repaint();
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Run with: parentID playerID
    public static void main(String[] args) {
        int parentID = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        int playerID = args.length > 1 ? Integer.parseInt(args[1]) : 1;
        SwingUtilities.invokeLater(() -> new ForeignAccessView(parentID, playerID).setVisible(true));
    }
}
