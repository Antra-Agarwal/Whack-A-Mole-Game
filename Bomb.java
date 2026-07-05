import javax.swing.ImageIcon;

public class Bomb extends HoleOccupant {

    private static final int SCORE_VALUE = -500;
    private static final int ACTIVE_TICKS = 4;
    private static final ImageIcon ICON =
        loadIcon("images/bomb.png");


    public Bomb() {
        super(ACTIVE_TICKS);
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

