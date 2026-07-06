/*
 * MIT 6.092 - Assignment 6.
 *
 * Bouncer moves a Sprite and reverses direction when it hits the edges of the
 * window. After the optional "Reducing Duplication" step, the shared movement
 * code lives in AbstractMover; Bouncer only supplies the edge-bounce behavior
 * via onMoved().
 */
public class Bouncer extends AbstractMover {

    /** Create a Bouncer that positions sprite at (startX, startY). */
    public Bouncer(int startX, int startY, Sprite sprite) {
        super(startX, startY, sprite);
    }

    /**
     * If we have hit an edge and are moving in the wrong direction, reverse
     * direction. We check the direction because if a box is placed near the
     * wall we would get "stuck" rather than moving in the right direction.
     */
    @Override
    protected void onMoved() {
        if ((x <= 0 && xDirection < 0) ||
                (x + sprite.getWidth() >= SimpleDraw.WIDTH && xDirection > 0)) {
            xDirection = -xDirection;
        }
        if ((y <= 0 && yDirection < 0) ||
                (y + sprite.getHeight() >= SimpleDraw.HEIGHT && yDirection > 0)) {
            yDirection = -yDirection;
        }
    }
}
