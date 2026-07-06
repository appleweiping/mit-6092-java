import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/*
 * Headless test harness for Assignment 6 (NOT part of the MIT submission).
 *
 * Advances the DrawGraphics scene offscreen and saves selected frames as PNG,
 * so the Mover/Sprite/Bouncer/StraightMover interaction can be verified with
 * real evidence without opening a Swing window.
 *
 * Usage: java RenderFrames <outputDir>
 */
public class RenderFrames {
    public static void main(String[] args) throws Exception {
        String outDir = args.length > 0 ? args[0] : ".";
        int w = SimpleDraw.WIDTH;
        int h = SimpleDraw.HEIGHT;

        DrawGraphics scene = new DrawGraphics();
        int[] snapshots = {0, 30, 90};
        int snapIdx = 0;
        int totalFrames = 91;

        for (int frame = 0; frame < totalFrames; frame++) {
            BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, w, h);

            scene.draw(g);
            g.dispose();

            if (snapIdx < snapshots.length && frame == snapshots[snapIdx]) {
                String name = String.format("a6_frame_%03d.png", frame);
                ImageIO.write(img, "png", new File(outDir, name));
                System.out.println("Wrote " + name + " (" + w + "x" + h + ")");
                snapIdx++;
            }
        }
        System.out.println("Assignment 6: rendered " + totalFrames
                + " frames offscreen, saved " + snapshots.length + " snapshots.");
    }
}
