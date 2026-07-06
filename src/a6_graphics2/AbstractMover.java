import java.awt.Graphics;

/*
 * MIT 6.092 - Assignment 6: optional "Reducing Duplication" step.
 *
 * Bouncer and StraightMover shared almost all of their code: the position and
 * direction fields, the constructor, setMovementVector(), and the "draw sprite
 * then advance position" logic. That common code lives here. Subclasses only
 * override onMoved(), the hook that runs after each step, to add any edge
 * behavior (Bouncer reverses direction at the walls; StraightMover does not).
 */
public abstract class AbstractMover implements Mover {
    protected int x;
    protected int y;
    protected int xDirection;
    protected int yDirection;
    protected final Sprite sprite;

    /** Positions sprite at (startX, startY). */
    public AbstractMover(int startX, int startY, Sprite sprite) {
        this.x = startX;
        this.y = startY;
        this.sprite = sprite;
    }

    /** Starts moving the object in the direction (xIncrement, yIncrement). */
    public void setMovementVector(int xIncrement, int yIncrement) {
        xDirection = xIncrement;
        yDirection = yIncrement;
    }

    /** Draws the sprite at its current position, then advances one step. */
    public void draw(Graphics surface) {
        // Draw the sprite
        sprite.draw(surface, x, y);

        // Move the object each time we draw it
        x += xDirection;
        y += yDirection;

        // Subclass-specific behavior after moving (e.g. bounce off edges).
        onMoved();
    }

    /** Hook invoked after each move. Default: do nothing. */
    protected void onMoved() {
        // no-op by default
    }
}
