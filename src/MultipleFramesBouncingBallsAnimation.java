import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import java.awt.Color;

public class MultipleFramesBouncingBallsAnimation {
    public static void main(String[] args) {
        GUI gui = new GUI("title", 600, 600);
        DrawSurface d;
        Sleeper sleeper = new Sleeper();

        // Gray frame: (50,50) .. (500,500)
        Ball[] gray = new Ball[] {
                new Ball(120, 400, 15, Color.BLUE),
                new Ball(220, 460, 40, Color.RED),
                new Ball(300, 140, 10, Color.ORANGE)
        };
        gray[0].setVelocity(2, 2);
        gray[1].setVelocity(1.5, 1.2);
        gray[2].setVelocity(3, 1);

        // Yellow frame: (450,450) .. (600,600)
        Ball[] yellow = new Ball[] {
                new Ball(520, 530, 50, Color.GRAY),
                new Ball(490, 565, 25, Color.MAGENTA),
                new Ball(555, 490, 35, Color.ORANGE)
        };
        yellow[0].setVelocity(-2, -1);
        yellow[1].setVelocity(2, -2);
        yellow[2].setVelocity(-1.2, 2.2);

        while (true) {
            d = gui.getDrawSurface();

            // frames
            d.setColor(Color.LIGHT_GRAY); d.fillRectangle(50, 50, 450, 450);
            d.setColor(Color.YELLOW);     d.fillRectangle(450, 450, 150, 150);
            d.setColor(Color.BLACK);      d.drawRectangle(50, 50, 450, 450);
            d.drawRectangle(450, 450, 150, 150);

            // move & draw gray
            for (Ball b : gray) {
                b.moveOneStepInBounds(50, 50, 500, 500);
                b.drawOn(d);
            }
            // move & draw yellow
            for (Ball b : yellow) {
                b.moveOneStepInBounds(450, 450, 600, 600);
                b.drawOn(d);
            }

            gui.show(d);
            sleeper.sleepFor(50);
        }
    }
}
