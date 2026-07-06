/*
 * MIT 6.092 - Assignment 6.
 *
 * StraightMover moves a Sprite in a straight line and lets it travel off the
 * edge of the screen (no bouncing). After the optional "Reducing Duplication"
 * step, all of its logic is the shared code in AbstractMover, so this class
 * only needs a constructor.
 */
public class StraightMover extends AbstractMover {

    /** Create a StraightMover that positions sprite at (startX, startY). */
    public StraightMover(int startX, int startY, Sprite sprite) {
        super(startX, startY, sprite);
    }

    // No onMoved() override: a StraightMover never changes direction, so it
    // simply moves off the edge of the screen.
}
