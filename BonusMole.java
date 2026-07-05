import javax.swing.ImageIcon;

public class BonusMole extends HoleOccupant {

    private static final int SCORE_VALUE = 1000;
    private static final int DURATION = 2;
    private static final ImageIcon ICON =
        loadIcon("images/bonus_mole.png");

    public BonusMole() {
        super(DURATION);
    }

    @Override
    public int whack() {
        return SCORE_VALUE;
    }

    @Override
    public ImageIcon getImageIcon() {
        return ICON;
    }
}

