import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import java.awt.Color;

public class BouncingBallAnimation {

    static private void drawAnimation(Point start, double dx, double dy) {
        GUI gui = new GUI("title", 200, 200);
        Sleeper sleeper = new Sleeper();

        // Create one ball starting at the given point
        Ball ball = new Ball((int)start.getX(), (int)start.getY(), 30, Color.BLACK);
        ball.setVelocity(dx, dy);

        while (true) {
            ball.moveOneStep();  // move according to velocity
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50);
        }
    }

    public static void main(String[] args) {
        Point start = new Point(100, 100);
        drawAnimation(start, 2, 1);
    }
}
