import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

/*
 * MIT 6.092 - Assignment 6: my own Sprite implementation.
 *
 * Draws a filled five-pointed star that fits within a bounding box of
 * (size x size), with its top-left corner at (leftX, topY). getWidth() and
 * getHeight() return the bounding size so the Bouncer knows when to turn.
 */
public class Star implements Sprite {
    private final int size;
    private final Color color;

    public Star(int size, Color color) {
        this.size = size;
        this.color = color;
    }

    public void draw(Graphics surface, int leftX, int topY) {
        double cx = leftX + size / 2.0;
        double cy = topY + size / 2.0;
        double outer = size / 2.0;
        double inner = outer * 0.4;

        int[] xs = new int[10];
        int[] ys = new int[10];
        for (int i = 0; i < 10; i++) {
            double radius = (i % 2 == 0) ? outer : inner;
            // Start pointing up (-90 degrees), 36 degrees between each vertex.
            double angle = Math.toRadians(-90 + i * 36);
            xs[i] = (int) Math.round(cx + radius * Math.cos(angle));
            ys[i] = (int) Math.round(cy + radius * Math.sin(angle));
        }
        Polygon star = new Polygon(xs, ys, 10);

        surface.setColor(color);
        surface.fillPolygon(star);
        surface.setColor(Color.BLACK);
        surface.drawPolygon(star);
    }

    public int getWidth() {
        return size;
    }

    public int getHeight() {
        return size;
    }
}
