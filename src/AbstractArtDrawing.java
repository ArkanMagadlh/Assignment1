import biuoop.GUI;
import biuoop.DrawSurface;
import java.util.Random;
import java.awt.Color;

public class AbstractArtDrawing {

    public static void main(String[] args) {
        GUI gui = new GUI("My Window", 400, 300);
        DrawSurface d = gui.getDrawSurface();
        Random rand = new Random();
Line [] lines = new Line[10];
Point [] points = new Point[10];
        for (int i = 0; i < 10; i++) {
            lines[i] = new Line(rand.nextInt(400), rand.nextInt(300), rand.nextInt(400), rand.nextInt(300));
            d.setColor(Color.BLACK);
            d.drawLine((int) lines[i].start.x, (int) lines[i].start.y, (int) lines[i].end.x, (int) lines[i].end.y);
          points[i] =lines[i].middle() ;
          d.setColor(Color.BLUE);
          d.fillCircle((int) points[i].x, (int) points[i].y, 3);
        }
        for(int j=0;j<10;j++){
            for(int i=j+1;i<10;i++){
                if(lines[i].isIntersecting(lines[j])){
                    d.setColor(Color.RED);
                    d.fillCircle((int) lines[i].intersectionWith(lines[j]).getX(), (int) lines[i].intersectionWith(lines[j]).getY(), 3);
                }
            }
        }
        gui.show(d);
    }
}
