import java.awt.Graphics;

/*
 * MIT 6.092 - Assignment 6: "Creating Interfaces" step.
 *
 * A Mover is anything that can draw and advance a Sprite each frame. Both
 * Bouncer and StraightMover implement this interface, which lets DrawGraphics
 * hold a single ArrayList<Mover> instead of separate lists per movement type.
 */
public interface Mover {
    /** Draws the sprite at its current position and advances it one step. */
    void draw(Graphics surface);

    /** Sets the per-frame movement offset. */
    void setMovementVector(int xIncrement, int yIncrement);
}
