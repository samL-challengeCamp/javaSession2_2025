import processing.core.PApplet;


public class Day9Animations extends PApplet {

    @Override
    public void settings() {
        size(800, 400);
    }

    @Override
    public void setup() {
        background(128, 0, 128);

        fill(0, 255, 0);
        rect(500, 100, 300, 600);

        fill(0, 128, 0);
        rect(650, 400, 100, 500);

        arc(400, 200, 800, 400, (float)0, (float)Math.PI);
    }

    public static void main(String[] args) {
        Day9Animations  program = new Day9Animations();
        PApplet.runSketch(new String[]{"Day9Animations"}, program);

    }
}
