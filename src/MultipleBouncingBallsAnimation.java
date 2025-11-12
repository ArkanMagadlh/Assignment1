import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import java.awt.Color;
import java.util.Random;

public class MultipleBouncingBallsAnimation {
    public static void main(String[] args) {
        GUI gui = new GUI("Multiple Balls", 600, 600);
        DrawSurface d;
        Sleeper sleeper = new Sleeper();
        Random rand = new Random();

        Ball[] balls = new Ball[args.length];
        for (int i = 0; i < args.length; i++) {
            int radius = Integer.parseInt(args[i]);
            int x = rand.nextInt(600 - 2 * radius) + radius;
            int y = rand.nextInt(600 - 2 * radius) + radius;
            Color color = new Color(rand.nextInt(255), rand.nextInt(255), rand.nextInt(255));

            balls[i] = new Ball(x, y, radius, color);

            // give random movement
            double dx = rand.nextDouble() * 4 - 2; // between -2 and 2
            double dy = rand.nextDouble() * 4 - 2;
            balls[i].setVelocity(dx, dy);
        }

        while (true) {
            d = gui.getDrawSurface();

            for (Ball ball : balls) {
                ball.moveOneStep();
                ball.drawOn(d);
            }

            gui.show(d);
            sleeper.sleepFor(50);
        }
    }
}
