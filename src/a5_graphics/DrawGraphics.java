import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

/*
 * MIT 6.092 - Assignment 5: Graphics!
 *
 * Part One: draw at least three different shapes in the window.
 * Part Two: add three BouncingBox instances moving in different directions,
 *           held in an ArrayList, and draw each one every frame.
 *
 * Only this class is modified for the assignment; SimpleDraw and BouncingBox
 * are the MIT-provided framework classes and are left unchanged.
 */
public class DrawGraphics {
    // Three bouncing boxes, each moving in a different direction.
    private ArrayList<BouncingBox> boxes;

    /** Initializes this class for drawing. */
    public DrawGraphics() {
        boxes = new ArrayList<BouncingBox>();

        BouncingBox red = new BouncingBox(200, 50, Color.RED);
        red.setMovementVector(3, 0);     // moves right
        boxes.add(red);

        BouncingBox blue = new BouncingBox(150, 150, Color.BLUE);
        blue.setMovementVector(-2, 2);   // moves down-left
        boxes.add(blue);

        BouncingBox green = new BouncingBox(80, 250, new Color(0, 150, 0));
        green.setMovementVector(1, -3);  // moves up-right
        boxes.add(green);
    }

    /** Draw the contents of the window on surface. Called 20 times per second. */
    public void draw(Graphics surface) {
        // Part One: at least three different static shapes.

        // 1. A diagonal line.
        surface.setColor(Color.LIGHT_GRAY);
        surface.drawLine(0, 0, 300, 300);

        // 2. A filled oval (sun).
        surface.setColor(Color.ORANGE);
        surface.fillOval(230, 20, 50, 50);

        // 3. An arc.
        surface.setColor(Color.MAGENTA);
        surface.drawArc(20, 200, 80, 80, 0, 180);

        // 4. Some text.
        surface.setColor(Color.DARK_GRAY);
        surface.drawString("6.092 Graphics!", 90, 20);

        // Part Two: draw each bouncing box from the ArrayList.
        for (BouncingBox box : boxes) {
            box.draw(surface);
        }
    }
}
