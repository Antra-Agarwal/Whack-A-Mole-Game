import javax.swing.ImageIcon;
import java.io.File;
import java.awt.Image;


public abstract class HoleOccupant {

    
    private boolean visibleFlag;
    private int remainingTicks;

    protected HoleOccupant(int lifespanTicks) {
        this.visibleFlag = true;
        this.remainingTicks = lifespanTicks;
    }

    
    public abstract int whack();
    public abstract ImageIcon getImageIcon();
    public boolean tick() {
        if (remainingTicks > 0) {
            remainingTicks--;
        }
        if (remainingTicks <= 0) {
            hide();
        }
        return isVisible();
    }

    public boolean isVisible() {
        return visibleFlag;
    }

    public void hide() {
        this.visibleFlag = false;
    }

    protected static final int ICON_TARGET_SIZE = 80;
    protected static ImageIcon loadIcon(String path) {
        File file = new File(path);
        System.out.println("Trying to load icon: " + file.getAbsolutePath()
                           + " exists=" + file.exists());
        if (!file.exists()) {
            return null;
        }

        ImageIcon originalIcon = new ImageIcon(path);
        int originalWidth = originalIcon.getIconWidth();
        int originalHeight = originalIcon.getIconHeight();

        if (originalWidth <= 0 || originalHeight <= 0) {
           
            return originalIcon;
        }

        
        double scaleFactor = Math.min(
                (double) ICON_TARGET_SIZE / originalWidth,
                (double) ICON_TARGET_SIZE / originalHeight
        );

        int scaledWidth = (int) (originalWidth * scaleFactor);
        int scaledHeight = (int) (originalHeight * scaleFactor);

        Image scaledImage = originalIcon.getImage()
                .getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }
}
