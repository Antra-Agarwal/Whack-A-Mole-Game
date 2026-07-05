import javax.swing.ImageIcon;

public class Mole extends HoleOccupant {

    private static final int SCORE_VALUE = 100;
    private static final int LIFESPAN_TICKS = 3;
    private static final ImageIcon ICON =
        loadIcon("images/mole.png");


    public Mole() {
        super(LIFESPAN_TICKS);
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

