import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/*
 * Headless test harness for Assignment 5 (NOT part of the MIT submission).
 *
 * The real program (SimpleDraw) opens a Swing window and animates at 20 FPS.
 * On a headless / CPU-only machine we instead advance the same DrawGraphics
 * animation offscreen and save selected frames as PNG images, so the drawing
 * and ArrayList-of-BouncingBox animation can be verified with real evidence.
 *
 * Usage: java RenderFrames <outputDir>
 * Produces frame_000.png, frame_040.png, frame_120.png (start / mid / later).
 */
public class RenderFrames {
    public static void main(String[] args) throws Exception {
        String outDir = args.length > 0 ? args[0] : ".";
        int w = SimpleDraw.WIDTH;
        int h = SimpleDraw.HEIGHT;

        DrawGraphics scene = new DrawGraphics();
        int[] snapshots = {0, 40, 120};
        int snapIdx = 0;
        int totalFrames = 121;

        for (int frame = 0; frame < totalFrames; frame++) {
            BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, w, h);

            scene.draw(g);   // advances the boxes one step and draws everything
            g.dispose();

            if (snapIdx < snapshots.length && frame == snapshots[snapIdx]) {
                String name = String.format("a5_frame_%03d.png", frame);
                ImageIO.write(img, "png", new File(outDir, name));
                System.out.println("Wrote " + name + " (" + w + "x" + h + ")");
                snapIdx++;
            }
        }
        System.out.println("Assignment 5: rendered " + totalFrames
                + " frames offscreen, saved " + snapshots.length + " snapshots.");
    }
}
