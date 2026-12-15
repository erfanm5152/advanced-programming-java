import java.awt.Color;

/**
 * an enum for color(Dye)
 *
 * @author emp81
 * @version 0.1
 */
public enum Dye {
    RED(Color.red), BLACK(Color.BLACK), BLUE(Color.BLUE), GREEN(Color.GREEN);
    //color
    private Color color;

    /**
     * Initialize the object
     *
     * @param color color
     */
    Dye(Color color) {
        this.color = color;
    }
}
