import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

/*
 * MIT 6.092 - Assignment 6: Graphics strikes back!
 *
 * Final state after all the required steps:
 *   - A custom non-rectangle Sprite (Star) was created.
 *   - Movement and drawing are split across Sprite (draws itself) and Mover
 *     (moves a sprite): Bouncer bounces off the walls, StraightMover walks off
 *     the screen.
 *   - A single Mover interface lets DrawGraphics hold ONE ArrayList<Mover>
 *     containing four objects: two Bouncers and two StraightMovers, mixing
 *     Rectangles and Stars.
 *
 * When run, two shapes bounce off the edges and two travel off the screen.
 */
public class DrawGraphics {
    private ArrayList<Mover> movers;

    /** Initializes this class for drawing. */
    public DrawGraphics() {
        movers = new ArrayList<Mover>();

        // Two bouncers: a rectangle and a star. They bounce off the edges.
        Rectangle redBox = new Rectangle(15, 20, Color.RED);
        Bouncer bouncingBox = new Bouncer(100, 170, redBox);
        bouncingBox.setMovementVector(3, 1);
        movers.add(bouncingBox);

        Star blueStar = new Star(30, Color.BLUE);
        Bouncer bouncingStar = new Bouncer(50, 40, blueStar);
        bouncingStar.setMovementVector(2, 3);
        movers.add(bouncingStar);

        // Two straight movers: a rectangle and a star. They move off the screen.
        Rectangle greenBox = new Rectangle(15, 20, new Color(0, 150, 0));
        StraightMover slidingBox = new StraightMover(20, 250, greenBox);
        slidingBox.setMovementVector(2, -1);
        movers.add(slidingBox);

        Star orangeStar = new Star(28, Color.ORANGE);
        StraightMover slidingStar = new StraightMover(200, 20, orangeStar);
        slidingStar.setMovementVector(-1, 2);
        movers.add(slidingStar);
    }

    /** Draw the contents of the window on surface. */
    public void draw(Graphics surface) {
        for (Mover mover : movers) {
            mover.draw(surface);
        }
    }
}
